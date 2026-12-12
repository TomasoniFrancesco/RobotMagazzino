package compilerPackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.antlr.runtime.EarlyExitException;
import org.antlr.runtime.MismatchedTokenException;
import org.antlr.runtime.NoViableAltException;
import org.antlr.runtime.RecognitionException;
import org.antlr.runtime.Token;

/**
 * Raccoglie errori e warning di tutte le fasi (lessicale, sintattica, semantica, runtime).
 * Un handler per file: il nome del file compare nei messaggi.
 */
public class SemanticHandler {
	private final String file;
	private final List<Diagnostic> errors = new ArrayList<>();
	private final List<Diagnostic> warnings = new ArrayList<>();
	private boolean syntaxProblems = false;

	public SemanticHandler(String file) {
		this.file = file;
	}

	// ------------------------------------------------------------ inserimento
	public void add(ErrorCode code, int line, int col, String detail) {
		Diagnostic d = new Diagnostic(code, file, line, col, detail);
		if (code.isSyntactic()) syntaxProblems = true;
		if (code.isWarning()) warnings.add(d); else errors.add(d);
	}

	public void add(ErrorCode code, Token tk, String detail) {
		if (tk == null) add(code, 0, 0, detail);
		else add(code, tk.getLine(), tk.getCharPositionInLine() + 1, detail);
	}

	public void lexicalError(int line, int col, String text) {
		add(ErrorCode.LEXICAL_ERROR, line, col + 1, "'" + text + "'");
	}

	/** Chiamato dalla displayRecognitionError dei parser generati. */
	public void syntaxError(RecognitionException e, String[] tokenNames) {
		Token tk = e.token;
		String found = (tk == null || tk.getType() == Token.EOF) ? "fine del file" : "'" + tk.getText() + "'";
		String msg;
		if (e instanceof MismatchedTokenException mte && mte.expecting >= 0 && mte.expecting < tokenNames.length)
			msg = "trovato " + found + ", atteso " + pretty(tokenNames[mte.expecting]);
		else if (e instanceof NoViableAltException || e instanceof EarlyExitException)
			msg = "trovato " + found + " dove non e' ammesso";
		else
			msg = "trovato " + found + " inatteso";
		int line = tk != null ? tk.getLine() : e.line;
		int col = tk != null ? tk.getCharPositionInLine() + 1 : e.charPositionInLine + 1;
		add(ErrorCode.SYNTAX_ERROR, line, col, msg);
	}

	private static final Map<String, String> SYMBOLS = Map.ofEntries(
			Map.entry("SC", "';'"), Map.entry("COMMA", "','"), Map.entry("LPAREN", "'('"),
			Map.entry("RPAREN", "')'"), Map.entry("LBRACE", "'{'"), Map.entry("RBRACE", "'}'"),
			Map.entry("ARROW", "'->'"), Map.entry("ID", "un identificatore"), Map.entry("INT", "un numero"),
			Map.entry("STRING", "una stringa"), Map.entry("EOF", "fine del file"),
			Map.entry("LT", "'<'"), Map.entry("LE", "'<='"), Map.entry("GT", "'>'"), Map.entry("GE", "'>='"),
			Map.entry("EQ", "'=='"), Map.entry("NE", "'!='"), Map.entry("PLUS", "'+'"), Map.entry("MINUS", "'-'"),
			Map.entry("X", "'x'"), Map.entry("E", "'e'"), Map.entry("O", "'o'"));

	/** Nome leggibile di un token: le parole chiave diventano 'avanza', 'pacco', ... */
	static String pretty(String tokenName) {
		if (SYMBOLS.containsKey(tokenName)) return SYMBOLS.get(tokenName);
		return "'" + tokenName.toLowerCase() + "'";
	}

	// ------------------------------------------------------------ consultazione
	public boolean hasErrors() { return !errors.isEmpty(); }
	public boolean hasWarnings() { return !warnings.isEmpty(); }
	public boolean hasSyntaxProblems() { return syntaxProblems; }

	/**
	 * Se ci sono errori lessicali/sintattici mostra solo quelli: gli errori semantici
	 * successivi sarebbero quasi sempre conseguenze del recupero dell'errore.
	 */
	public List<Diagnostic> getErrors() {
		if (!syntaxProblems) return errors;
		return errors.stream().filter(d -> d.code().isSyntactic()).toList();
	}

	public List<Diagnostic> getWarnings() {
		return syntaxProblems ? List.of() : warnings;
	}

	public String getFile() { return file; }
}
