package compilerPackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.antlr.runtime.Token;

import modelPackage.Direction;
import modelPackage.ParcelSpec;
import modelPackage.Position;
import modelPackage.RobotSpec;
import modelPackage.Warehouse;

/**
 * Azioni semantiche del file mappa: costruisce il Warehouse e controlla
 * coordinate, sovrapposizioni, identificatori e valori.
 */
public class MapBuilder {
	public static final int MIN_SIZE = 2, MAX_SIZE = 40;

	private final SemanticHandler sh;
	private Warehouse w;
	/** cosa occupa ogni cella, per il controllo CELLA_OCCUPATA */
	private final Map<Position, String> occupied = new HashMap<>();
	private final Set<String> ids = new HashSet<>();
	private final Map<String, Token> parcelDestTokens = new HashMap<>();
	private int robots = 0;

	public MapBuilder(SemanticHandler sh) {
		this.sh = sh;
	}

	/** Converte un token INT; i token "mancanti" creati dal recupero d'errore valgono -1. */
	public static int num(Token t) {
		if (t == null) return -1;
		try {
			return Integer.parseInt(t.getText());
		} catch (NumberFormatException e) {
			return -1;
		}
	}

	public void grid(Token name, Token wTk, Token hTk) {
		int wd = num(wTk), ht = num(hTk);
		if (wd < MIN_SIZE || wd > MAX_SIZE || ht < MIN_SIZE || ht > MAX_SIZE) {
			sh.add(ErrorCode.DIMENSIONI_NON_VALIDE, wTk, wd + " x " + ht);
			wd = Math.max(MIN_SIZE, Math.min(MAX_SIZE, wd));
			ht = Math.max(MIN_SIZE, Math.min(MAX_SIZE, ht));
		}
		String n = name == null ? "Magazzino" : name.getText().substring(1, name.getText().length() - 1);
		w = new Warehouse(n, wd, ht);
	}

	/** Controlla che la cella sia dentro la griglia e libera, poi la segna con 'what'. */
	private boolean place(Position p, Token where, String what) {
		if (w == null) return false;
		if (!w.inside(p)) {
			sh.add(ErrorCode.FUORI_MAPPA, where, what + " in " + p + ", griglia " + w.getWidth() + " x " + w.getHeight());
			return false;
		}
		String prev = occupied.get(p);
		if (prev != null) {
			// due ostacoli sulla stessa cella (es. muri che si incrociano) sono ammessi
			if (prev.equals("ostacolo") && what.equals("ostacolo")) return false;
			// il robot puo' partire dalla propria stazione di ricarica
			boolean dock = (prev.startsWith("robot") && what.startsWith("stazione"))
					|| (prev.startsWith("stazione") && what.startsWith("robot"));
			if (dock) return true;
			sh.add(ErrorCode.CELLA_OCCUPATA, where, what + " in " + p + " si sovrappone a " + prev);
			return false;
		}
		occupied.put(p, what);
		return true;
	}

	private boolean newId(Token id) {
		if (id == null) return false;
		if (!ids.add(id.getText())) {
			sh.add(ErrorCode.ID_DUPLICATO, id, "'" + id.getText() + "'");
			return false;
		}
		return true;
	}

	private boolean positive(Token t, String what) {
		if (num(t) <= 0) {
			sh.add(ErrorCode.VALORE_NON_VALIDO, t, what + " = " + (t == null ? "?" : t.getText()));
			return false;
		}
		return true;
	}

	public void robot(Token kw, Token id, Position p, Token pTk, Token dir, Token bat, Token cap) {
		robots++;
		if (robots > 1) {
			sh.add(ErrorCode.ROBOT_DUPLICATO, kw, id == null ? null : "'" + id.getText() + "'");
			return;
		}
		newId(id);
		boolean ok = place(p, pTk, "robot " + (id == null ? "" : id.getText()));
		ok &= positive(bat, "batteria");
		ok &= positive(cap, "portata");
		if (w != null && id != null && dir != null)
			w.setRobot(new RobotSpec(id.getText(), p, Direction.fromText(dir.getText()), Math.max(1, num(bat)), Math.max(1, num(cap))));
	}

	public void obstacle(Position p, Token pTk) {
		if (place(p, pTk, "ostacolo")) w.addObstacle(p);
	}

	public void wall(Position a, Token aTk, Position b, Token bTk) {
		if (a.x() != b.x() && a.y() != b.y()) {
			sh.add(ErrorCode.MURO_NON_RETTILINEO, aTk, "da " + a + " a " + b);
			return;
		}
		int dx = Integer.signum(b.x() - a.x()), dy = Integer.signum(b.y() - a.y());
		Position p = a;
		while (true) {
			if (place(p, aTk, "ostacolo")) w.addObstacle(p);
			if (p.equals(b)) break;
			p = new Position(p.x() + dx, p.y() + dy);
		}
	}

	public void station(Position p, Token pTk) {
		if (place(p, pTk, "stazione di ricarica")) w.addStation(p);
	}

	public void delivery(Token id, Position p, Token pTk) {
		if (id == null) return;
		boolean ok = newId(id);
		if (place(p, pTk, "consegna " + id.getText()) && ok) w.addDelivery(id.getText(), p);
	}

	public void parcel(Token id, Position p, Token pTk, Token weight, Token dest) {
		if (id == null) return;
		boolean ok = newId(id);
		ok &= positive(weight, "peso");
		ok &= place(p, pTk, "pacco " + id.getText());
		if (ok && dest != null) {
			w.addParcel(new ParcelSpec(id.getText(), p, num(weight), dest.getText(), id.getLine()));
			parcelDestTokens.put(id.getText(), dest);
		}
	}

	/** Controlli globali, eseguibili solo a mappa letta per intero. */
	public Warehouse finish() {
		if (w == null) return null;
		if (robots == 0)
			sh.add(ErrorCode.ROBOT_ASSENTE, 0, 0, null);
		Set<String> usedDeliveries = new HashSet<>();
		for (ParcelSpec p : w.getParcels().values()) {
			if (!w.getDeliveries().containsKey(p.destination()))
				sh.add(ErrorCode.DESTINAZIONE_INESISTENTE, parcelDestTokens.get(p.id()),
						"pacco " + p.id() + " -> '" + p.destination() + "'");
			usedDeliveries.add(p.destination());
			if (w.getRobot() != null && p.weight() > w.getRobot().capacity())
				sh.add(ErrorCode.PACCO_TROPPO_PESANTE, p.line(), 0,
						p.id() + " pesa " + p.weight() + ", portata " + w.getRobot().capacity());
		}
		for (String d : w.getDeliveries().keySet())
			if (!usedDeliveries.contains(d))
				sh.add(ErrorCode.CONSEGNA_INUTILIZZATA, 0, 0, d);
		if (!w.hasStations())
			sh.add(ErrorCode.NESSUNA_RICARICA, 0, 0, null);
		return w;
	}
}
