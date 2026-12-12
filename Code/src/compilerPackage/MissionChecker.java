package compilerPackage;

import java.util.List;

import org.antlr.runtime.Token;

import interpreterPackage.Ast;
import interpreterPackage.Ast.Instr;
import modelPackage.Warehouse;

/**
 * Azioni semantiche del programma missione: costruisce l'AST ed esegue i
 * controlli statici che si possono fare conoscendo la mappa ma senza simulare.
 */
public class MissionChecker {
	private final SemanticHandler sh;
	private final Warehouse w;

	public MissionChecker(SemanticHandler sh, Warehouse w) {
		this.sh = sh;
		this.w = w;
	}

	private static int line(Token t) { return t == null ? 0 : t.getLine(); }

	private static String text(Token t) { return t == null ? null : t.getText(); }

	// ------------------------------------------------------------ riferimenti alla mappa
	/** Il pacco nominato deve esistere nella mappa. */
	public String parcel(Token id) {
		if (id == null) return null;
		if (!w.getParcels().containsKey(id.getText()))
			sh.add(ErrorCode.PACCO_SCONOSCIUTO, id, "'" + id.getText() + "'");
		return id.getText();
	}

	/** Il punto di consegna nominato deve esistere nella mappa. */
	public String delivery(Token id) {
		if (id == null) return null;
		if (!w.getDeliveries().containsKey(id.getText()))
			sh.add(ErrorCode.CONSEGNA_SCONOSCIUTA, id, "'" + id.getText() + "'");
		return id.getText();
	}

	// ------------------------------------------------------------ istruzioni
	public Instr avanza(Token kw, Token n) {
		int cells = n == null ? 1 : MapBuilder.num(n);
		if (n != null && cells <= 0) {
			sh.add(ErrorCode.PARAMETRO_NON_VALIDO, n, "avanza " + n.getText());
		} else if (cells >= Math.max(w.getWidth(), w.getHeight())) {
			sh.add(ErrorCode.SPOSTAMENTO_IMPOSSIBILE, n,
					"avanza " + cells + " in una griglia " + w.getWidth() + " x " + w.getHeight());
		}
		return new Ast.Avanza(line(kw), cells);
	}

	public Instr ruota(Token kw, Token side) {
		return new Ast.Ruota(line(kw), side != null && side.getText().equals("destra"));
	}

	public Instr raccogli(Token kw, Token id) { return new Ast.Raccogli(line(kw), parcel(id)); }

	public Instr deposita(Token kw, Token id) { return new Ast.Deposita(line(kw), parcel(id)); }

	public Instr ricarica(Token kw) { return new Ast.Ricarica(line(kw)); }

	public Instr ferma(Token kw) { return new Ast.Ferma(line(kw)); }

	public Instr ripeti(Token kw, Token n, List<Instr> body) {
		int times = MapBuilder.num(n);
		if (times == 0 || body.isEmpty())
			sh.add(ErrorCode.BLOCCO_MAI_ESEGUITO, kw, times == 0 ? "ripeti 0" : "blocco vuoto");
		return new Ast.Ripeti(line(kw), Math.max(0, times), body);
	}

	public Instr mentre(Token kw, Ast.Cond c, List<Instr> body) {
		checkConstant(kw, c);
		return new Ast.Mentre(line(kw), c, body);
	}

	public Instr se(Token kw, Ast.Cond c, List<Instr> then, List<Instr> otherwise) {
		checkConstant(kw, c);
		return new Ast.Se(line(kw), c, then, otherwise);
	}

	private void checkConstant(Token kw, Ast.Cond c) {
		if (c != null && c.isConstant())
			sh.add(ErrorCode.CONDIZIONE_COSTANTE, kw, null);
	}

	/** Dopo 'ferma' nello stesso blocco nulla viene eseguito. */
	public void unreachable(Token kw) {
		sh.add(ErrorCode.CODICE_IRRAGGIUNGIBILE, kw, null);
	}

	// ------------------------------------------------------------ condizioni ed espressioni
	public Ast.Cond sensor(Ast.Sensor s, String arg) { return new Ast.SensorCond(s, arg); }

	public Ast.Expr number(Token n) { return new Ast.Num(Math.max(0, MapBuilder.num(n))); }

	public Ast.Cond compare(Ast.Expr a, Token op, Ast.Expr b) {
		Ast.CmpOp o = switch (text(op) == null ? "==" : op.getText()) {
			case "<" -> Ast.CmpOp.LT;
			case "<=" -> Ast.CmpOp.LE;
			case ">" -> Ast.CmpOp.GT;
			case ">=" -> Ast.CmpOp.GE;
			case "!=" -> Ast.CmpOp.NE;
			default -> Ast.CmpOp.EQ;
		};
		return new Ast.Compare(a, o, b);
	}
}
