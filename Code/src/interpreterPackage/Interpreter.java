package interpreterPackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import compilerPackage.ErrorCode;
import interpreterPackage.Ast.Instr;
import modelPackage.Direction;
import modelPackage.ParcelSpec;
import modelPackage.Position;
import modelPackage.RobotSpec;
import modelPackage.Warehouse;

/**
 * Esegue la missione sul modello del magazzino controllando a ogni azione
 * i vincoli di movimento, energia e carico.
 */
public class Interpreter {
	// ---- modello dei consumi (ipotesi di lavoro, vedi documento) ----
	public static final int COSTO_PASSO = 1;          // per cella, a vuoto
	public static final int COSTO_PASSO_CARICO = 2;   // per cella, con almeno un pacco a bordo
	public static final int COSTO_ROTAZIONE = 0;
	public static final int COSTO_MANIPOLAZIONE = 1;  // raccogli / deposita
	public static final int MAX_PASSI = 10_000;

	/** Stato mutabile di un pacco durante la simulazione. */
	static final class Parcel {
		final ParcelSpec spec;
		Position pos;        // null se a bordo del robot
		boolean carried, delivered;
		Parcel(ParcelSpec s) { spec = s; pos = s.start(); }
	}

	private final Warehouse w;
	private final RobotSpec rs;
	private Position pos;
	private Direction dir;
	private int battery;
	private final Map<String, Parcel> parcels = new LinkedHashMap<>();
	private final List<String> carried = new ArrayList<>(); // ordine di raccolta
	private final List<Snapshot> history = new ArrayList<>();
	private int ticks = 0;

	private static final class StopSignal extends RuntimeException {
		StopSignal() { super(null, null, false, false); }
	}

	public Interpreter(Warehouse w) {
		this.w = w;
		this.rs = w.getRobot();
		this.pos = rs.start();
		this.dir = rs.direction();
		this.battery = rs.battery();
		for (ParcelSpec p : w.getParcels().values())
			parcels.put(p.id(), new Parcel(p));
	}

	// ================================================================ esecuzione
	public static final class Result {
		public final List<Snapshot> history;
		public final RobotRuntimeError error;     // null se nessun errore
		public final List<String> undelivered;
		Result(List<Snapshot> h, RobotRuntimeError e, List<String> u) { history = h; error = e; undelivered = u; }
		public boolean success() { return error == null && undelivered.isEmpty(); }
	}

	public Result run(Ast.Mission m) {
		record("inizio", 0);
		RobotRuntimeError err = null;
		try {
			execBlock(m.body());
		} catch (StopSignal s) {
			// 'ferma': fine regolare della missione
		} catch (RobotRuntimeError e) {
			err = e;
		}
		List<String> undelivered = new ArrayList<>();
		for (Parcel p : parcels.values())
			if (!p.delivered) undelivered.add(p.spec.id());
		return new Result(history, err, undelivered);
	}

	void execBlock(List<Instr> block) throws RobotRuntimeError {
		for (Instr i : block) i.exec(this);
	}

	/** Conta i passi di calcolo: oltre MAX_PASSI si assume un ciclo infinito. */
	void tick(int line) throws RobotRuntimeError {
		if (++ticks > MAX_PASSI)
			throw new RobotRuntimeError(ErrorCode.LIMITE_PASSI, line, "limite " + MAX_PASSI);
	}

	private void consume(int amount, int line, String what) throws RobotRuntimeError {
		if (battery < amount)
			throw new RobotRuntimeError(ErrorCode.BATTERIA_ESAURITA, line,
					what + " richiede " + amount + ", batteria " + battery + " in " + pos);
		battery -= amount;
	}

	private int load() {
		int l = 0;
		for (String id : carried) l += parcels.get(id).spec.weight();
		return l;
	}

	// ================================================================ azioni
	void avanza(Ast.Avanza a) throws RobotRuntimeError {
		for (int i = 0; i < a.cells; i++) {
			tick(a.line);
			Position next = pos.step(dir);
			if (!w.inside(next))
				throw new RobotRuntimeError(ErrorCode.USCITA_MAPPA, a.line, "da " + pos + " verso " + dir.nome());
			if (w.isObstacle(next))
				throw new RobotRuntimeError(ErrorCode.COLLISIONE, a.line, "ostacolo in " + next);
			consume(carried.isEmpty() ? COSTO_PASSO : COSTO_PASSO_CARICO, a.line, "il movimento");
			pos = next;
			record("avanza -> " + pos, a.line);
		}
	}

	void ruota(Ast.Ruota r) throws RobotRuntimeError {
		tick(r.line);
		consume(COSTO_ROTAZIONE, r.line, "la rotazione");
		dir = r.right ? dir.destra() : dir.sinistra();
		record("ruota " + (r.right ? "destra" : "sinistra") + " -> " + dir.nome(), r.line);
	}

	void raccogli(Ast.Raccogli r) throws RobotRuntimeError {
		tick(r.line);
		Parcel p;
		if (r.parcel != null) {
			p = parcels.get(r.parcel);
			if (p.delivered)
				throw new RobotRuntimeError(ErrorCode.PACCO_GIA_CONSEGNATO, r.line, r.parcel);
			if (p.carried || !pos.equals(p.pos))
				throw new RobotRuntimeError(ErrorCode.PACCO_ASSENTE, r.line,
						r.parcel + (p.carried ? " e' gia' a bordo" : " si trova in " + p.pos + ", il robot in " + pos));
		} else {
			p = parcelHere();
			if (p == null)
				throw new RobotRuntimeError(ErrorCode.PACCO_ASSENTE, r.line, "cella " + pos);
		}
		if (load() + p.spec.weight() > rs.capacity())
			throw new RobotRuntimeError(ErrorCode.PORTATA_SUPERATA, r.line,
					"carico " + load() + " + " + p.spec.id() + " (" + p.spec.weight() + ") > portata " + rs.capacity());
		consume(COSTO_MANIPOLAZIONE, r.line, "la raccolta");
		p.carried = true;
		p.pos = null;
		carried.add(p.spec.id());
		record("raccogli " + p.spec.id(), r.line);
	}

	void deposita(Ast.Deposita d) throws RobotRuntimeError {
		tick(d.line);
		List<String> toDrop = new ArrayList<>();
		if (d.parcel != null) {
			if (!carried.contains(d.parcel))
				throw new RobotRuntimeError(ErrorCode.PACCO_NON_A_BORDO, d.line, d.parcel);
			toDrop.add(d.parcel);
		} else {
			if (carried.isEmpty())
				throw new RobotRuntimeError(ErrorCode.PACCO_NON_A_BORDO, d.line, "il robot e' vuoto");
			toDrop.addAll(carried);
		}
		consume(COSTO_MANIPOLAZIONE, d.line, "il deposito");
		StringBuilder sb = new StringBuilder("deposita");
		for (String id : toDrop) {
			Parcel p = parcels.get(id);
			carried.remove(id);
			p.carried = false;
			p.pos = pos;
			p.delivered = pos.equals(w.getDeliveries().get(p.spec.destination()));
			sb.append(' ').append(id).append(p.delivered ? " (consegnato)" : " (fuori destinazione)");
		}
		record(sb.toString(), d.line);
	}

	void ricarica(Ast.Ricarica r) throws RobotRuntimeError {
		tick(r.line);
		if (!w.isStation(pos))
			throw new RobotRuntimeError(ErrorCode.RICARICA_NON_DISPONIBILE, r.line, "cella " + pos);
		battery = rs.battery();
		record("ricarica", r.line);
	}

	void ferma(Ast.Ferma f) {
		record("ferma", f.line);
		throw new StopSignal();
	}

	private Parcel parcelHere() {
		for (Parcel p : parcels.values())
			if (!p.carried && !p.delivered && pos.equals(p.pos)) return p;
		return null;
	}

	// ================================================================ sensori
	boolean sense(Ast.Sensor s, String arg) {
		switch (s) {
			case OSTACOLO: case LIBERO: {
				Position next = pos.step(dir);
				boolean blocked = !w.inside(next) || w.isObstacle(next);
				return s == Ast.Sensor.OSTACOLO ? blocked : !blocked;
			}
			case SU_PACCO:
				if (arg == null) return parcelHere() != null;
				Parcel p = parcels.get(arg);
				return !p.carried && pos.equals(p.pos);
			case SU_CONSEGNA:
				if (arg == null) return w.deliveryAt(pos) != null;
				return pos.equals(w.getDeliveries().get(arg));
			case SU_RICARICA:
				return w.isStation(pos);
			case TRASPORTA:
				return arg == null ? !carried.isEmpty() : carried.contains(arg);
			case RIVOLTO:
				return dir == Direction.fromText(arg);
			default:
				return false;
		}
	}

	int read(Ast.Quantity q, String arg) {
		switch (q) {
			case BATTERIA: return battery;
			case CARICO: return load();
			case PORTATA: return rs.capacity();
			case PESO: {
				if (arg != null) return parcels.get(arg).spec.weight();
				Parcel p = parcelHere();
				return p == null ? 0 : p.spec.weight();
			}
			case RIMASTI: {
				int n = 0;
				for (Parcel p : parcels.values()) if (!p.delivered) n++;
				return n;
			}
			default: return 0;
		}
	}

	// ================================================================ storico
	private void record(String action, int line) {
		Map<String, Position> floor = new LinkedHashMap<>();
		List<String> delivered = new ArrayList<>();
		for (Parcel p : parcels.values()) {
			if (p.pos != null) floor.put(p.spec.id(), p.pos);
			if (p.delivered) delivered.add(p.spec.id());
		}
		history.add(new Snapshot(history.size(), line, action, pos, dir, battery, load(),
				List.copyOf(carried), floor, delivered));
	}

	public Warehouse getWarehouse() { return w; }
}
