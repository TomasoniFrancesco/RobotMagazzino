package interpreterPackage;

import java.util.List;

import modelPackage.Direction;

/**
 * Albero sintattico astratto della missione, costruito dalle azioni del parser.
 * Ogni nodo sa eseguirsi (istruzioni) o valutarsi (condizioni, espressioni)
 * sullo stato corrente dell'interprete.
 */
public final class Ast {
	private Ast() {}

	// =============================================================== missione
	public record Mission(String name, List<Instr> body) {}

	// =============================================================== istruzioni
	public static abstract class Instr {
		public final int line;
		protected Instr(int line) { this.line = line; }
		public abstract void exec(Interpreter in) throws RobotRuntimeError;
	}

	public static class Avanza extends Instr {
		public final int cells;
		public Avanza(int line, int cells) { super(line); this.cells = cells; }
		public void exec(Interpreter in) throws RobotRuntimeError { in.avanza(this); }
	}

	public static class Ruota extends Instr {
		public final boolean right;
		public Ruota(int line, boolean right) { super(line); this.right = right; }
		public void exec(Interpreter in) throws RobotRuntimeError { in.ruota(this); }
	}

	/** parcel == null: raccoglie il pacco presente nella cella. */
	public static class Raccogli extends Instr {
		public final String parcel;
		public Raccogli(int line, String parcel) { super(line); this.parcel = parcel; }
		public void exec(Interpreter in) throws RobotRuntimeError { in.raccogli(this); }
	}

	/** parcel == null: deposita tutti i pacchi trasportati. */
	public static class Deposita extends Instr {
		public final String parcel;
		public Deposita(int line, String parcel) { super(line); this.parcel = parcel; }
		public void exec(Interpreter in) throws RobotRuntimeError { in.deposita(this); }
	}

	public static class Ricarica extends Instr {
		public Ricarica(int line) { super(line); }
		public void exec(Interpreter in) throws RobotRuntimeError { in.ricarica(this); }
	}

	public static class Ferma extends Instr {
		public Ferma(int line) { super(line); }
		public void exec(Interpreter in) throws RobotRuntimeError { in.ferma(this); }
	}

	public static class Ripeti extends Instr {
		public final int times;
		public final List<Instr> body;
		public Ripeti(int line, int times, List<Instr> body) { super(line); this.times = times; this.body = body; }
		public void exec(Interpreter in) throws RobotRuntimeError {
			for (int i = 0; i < times; i++) {
				in.tick(line);
				in.execBlock(body);
			}
		}
	}

	public static class Mentre extends Instr {
		public final Cond cond;
		public final List<Instr> body;
		public Mentre(int line, Cond cond, List<Instr> body) { super(line); this.cond = cond; this.body = body; }
		public void exec(Interpreter in) throws RobotRuntimeError {
			while (true) {
				in.tick(line); // conta anche le iterazioni a vuoto: intercetta i cicli infiniti
				if (!cond.eval(in)) break;
				in.execBlock(body);
			}
		}
	}

	public static class Se extends Instr {
		public final Cond cond;
		public final List<Instr> then, otherwise; // otherwise puo' essere null
		public Se(int line, Cond cond, List<Instr> then, List<Instr> otherwise) {
			super(line); this.cond = cond; this.then = then; this.otherwise = otherwise;
		}
		public void exec(Interpreter in) throws RobotRuntimeError {
			if (cond.eval(in)) in.execBlock(then);
			else if (otherwise != null) in.execBlock(otherwise);
		}
	}

	// =============================================================== condizioni
	public interface Cond {
		boolean eval(Interpreter in);
		/** true se il valore non dipende dallo stato (serve per il warning CONDIZIONE_COSTANTE). */
		default boolean isConstant() { return false; }
	}

	public record And(Cond a, Cond b) implements Cond {
		public boolean eval(Interpreter in) { return a.eval(in) && b.eval(in); }
		public boolean isConstant() { return a.isConstant() && b.isConstant(); }
	}

	public record Or(Cond a, Cond b) implements Cond {
		public boolean eval(Interpreter in) { return a.eval(in) || b.eval(in); }
		public boolean isConstant() { return a.isConstant() && b.isConstant(); }
	}

	public record Not(Cond a) implements Cond {
		public boolean eval(Interpreter in) { return !a.eval(in); }
		public boolean isConstant() { return a.isConstant(); }
	}

	/** Sensori booleani del robot. arg = id facoltativo (pacco/consegna) o direzione. */
	public enum Sensor { OSTACOLO, LIBERO, SU_PACCO, SU_CONSEGNA, SU_RICARICA, TRASPORTA, RIVOLTO }

	public record SensorCond(Sensor sensor, String arg) implements Cond {
		public boolean eval(Interpreter in) { return in.sense(sensor, arg); }
	}

	public enum CmpOp {
		LT("<"), LE("<="), GT(">"), GE(">="), EQ("=="), NE("!=");
		public final String sym;
		CmpOp(String s) { sym = s; }
		boolean apply(int a, int b) {
			return switch (this) {
				case LT -> a < b; case LE -> a <= b; case GT -> a > b;
				case GE -> a >= b; case EQ -> a == b; case NE -> a != b;
			};
		}
	}

	public record Compare(Expr left, CmpOp op, Expr right) implements Cond {
		public boolean eval(Interpreter in) { return op.apply(left.eval(in), right.eval(in)); }
		public boolean isConstant() { return left.isConstant() && right.isConstant(); }
	}

	// =============================================================== espressioni intere
	public interface Expr {
		int eval(Interpreter in);
		default boolean isConstant() { return false; }
	}

	public record Num(int value) implements Expr {
		public int eval(Interpreter in) { return value; }
		public boolean isConstant() { return true; }
	}

	public record BinOp(Expr a, boolean plus, Expr b) implements Expr {
		public int eval(Interpreter in) { return plus ? a.eval(in) + b.eval(in) : a.eval(in) - b.eval(in); }
		public boolean isConstant() { return a.isConstant() && b.isConstant(); }
	}

	/** Valori letti dallo stato del robot. arg = id del pacco per PESO (facoltativo). */
	public enum Quantity { BATTERIA, CARICO, PORTATA, PESO, RIMASTI }

	public record Read(Quantity q, String arg) implements Expr {
		public int eval(Interpreter in) { return in.read(q, arg); }
	}

	public static Direction dir(String s) { return Direction.fromText(s); }
}
