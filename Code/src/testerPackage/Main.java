package testerPackage;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;

import org.antlr.runtime.ANTLRFileStream;
import org.antlr.runtime.Lexer;
import org.antlr.runtime.Token;

import compilerPackage.Diagnostic;
import compilerPackage.MapGrammarLexer;
import compilerPackage.MissionGrammarLexer;
import compilerPackage.RobotCompiler;
import compilerPackage.RobotCompiler.MapResult;
import compilerPackage.RobotCompiler.MissionResult;
import compilerPackage.SemanticHandler;
import interpreterPackage.Interpreter;
import interpreterPackage.Snapshot;

/**
 * Driver a riga di comando (in attesa della GUI).
 *
 *   tokens  <file.mappa|file.missione>     stampa i token (test del lexer)
 *   check   <file.mappa> [file.missione]   analisi lessicale, sintattica e semantica
 *   run     <file.mappa> <file.missione>   analisi + simulazione passo passo
 *   test    [cartella Esempi]              esegue tutti gli esempi e confronta con l'esito atteso
 */
public class Main {
	static final String RESET = "\033[0m", RED = "\033[0;31m", YELLOW = "\033[0;33m", GREEN = "\033[0;32m";
	static boolean color = System.console() != null;

	public static void main(String[] args) throws IOException {
		if (args.length == 0) { usage(); return; }
		switch (args[0]) {
			case "tokens" -> tokens(args[1]);
			case "check" -> {
				MapResult mr = checkMap(args[1], true);
				if (mr.ok() && args.length > 2) checkMission(args[2], mr, true);
			}
			case "run" -> run(args[1], args[2], true);
			case "test" -> System.exit(ExampleRunner.runAll(args.length > 1 ? args[1] : "Esempi") ? 0 : 1);
			default -> usage();
		}
	}

	static void usage() {
		System.out.println("""
				Uso:
				  tokens <file>                      test del lexer
				  check  <mappa> [missione]          controlli lessicali, sintattici e semantici
				  run    <mappa> <missione>          controlli + simulazione
				  test   [cartella Esempi]           collaudo automatico di tutti gli esempi""");
	}

	static String c(String col, String s) { return color ? col + s + RESET : s; }

	// ------------------------------------------------------------------ tokens
	static void tokens(String path) throws IOException {
		Lexer lexer = path.endsWith(".mappa")
				? new MapGrammarLexer(new ANTLRFileStream(path, "UTF-8"), new SemanticHandler(path))
				: new MissionGrammarLexer(new ANTLRFileStream(path, "UTF-8"), new SemanticHandler(path));
		String[] names = path.endsWith(".mappa")
				? new compilerPackage.MapGrammarParser(null).getTokenNames()
				: new compilerPackage.MissionGrammarParser(null).getTokenNames();
		Token tk;
		int i = 1;
		while ((tk = lexer.nextToken()).getType() != Token.EOF) {
			if (tk.getChannel() == Token.HIDDEN_CHANNEL) continue;
			System.out.printf("Token %3d (%d,%d)\t%-12s %s%n", i++, tk.getLine(), tk.getCharPositionInLine() + 1,
					names[tk.getType()], tk.getText());
		}
	}

	// ------------------------------------------------------------------ check
	static void print(SemanticHandler sh) {
		for (Diagnostic d : sh.getWarnings()) System.out.println(c(YELLOW, "  " + d));
		for (Diagnostic d : sh.getErrors()) System.out.println(c(RED, "  " + d));
	}

	static MapResult checkMap(String path, boolean verbose) throws IOException {
		MapResult mr = RobotCompiler.compileMap(path);
		if (verbose) {
			System.out.println("== Mappa " + path);
			print(mr.handler());
			if (mr.ok()) {
				System.out.println(c(GREEN, "  Mappa corretta: \"" + mr.warehouse().getName() + "\" "
						+ mr.warehouse().getWidth() + " x " + mr.warehouse().getHeight() + ", "
						+ mr.warehouse().getParcels().size() + " pacchi"));
				System.out.println(TextRenderer.render(mr.warehouse(), null));
				System.out.println(TextRenderer.LEGENDA);
			} else {
				System.out.println(c(RED, "  Mappa non valida: la missione non viene analizzata."));
			}
		}
		return mr;
	}

	static MissionResult checkMission(String path, MapResult mr, boolean verbose) throws IOException {
		MissionResult res = RobotCompiler.compileMission(path, mr.warehouse());
		if (verbose) {
			System.out.println("\n== Missione " + path);
			print(res.handler());
			if (res.ok()) System.out.println(c(GREEN, "  Missione \"" + res.mission().name() + "\" corretta."));
			else System.out.println(c(RED, "  Missione non valida: simulazione non avviata."));
		}
		return res;
	}

	// ------------------------------------------------------------------ run
	static Interpreter.Result run(String mapPath, String missionPath, boolean verbose) throws IOException {
		MapResult mr = checkMap(mapPath, verbose);
		if (!mr.ok()) return null;
		MissionResult res = checkMission(missionPath, mr, verbose);
		if (!res.ok()) return null;

		Interpreter.Result r = new Interpreter(mr.warehouse()).run(res.mission());
		if (!verbose) return r;

		System.out.println("\n== Simulazione");
		for (Snapshot s : r.history) {
			System.out.printf("  #%-3d riga %-3s %-40s pos %-7s %-6s batteria %3d   carico %3d %s%n",
					s.step(), s.line() == 0 ? "-" : String.valueOf(s.line()), s.action(), s.robot(),
					s.dir().nome(), s.battery(), s.load(), s.carried().isEmpty() ? "" : s.carried());
		}
		Snapshot last = r.history.get(r.history.size() - 1);
		System.out.println("\nStato finale:");
		System.out.println(TextRenderer.render(mr.warehouse(), last));
		if (r.error != null) {
			System.out.println(c(RED, "Errore a runtime in riga " + r.error.line + ": " + r.error.code.message
					+ (r.error.detail != null ? " (" + r.error.detail + ")" : "") + " [" + r.error.code + "]"));
			System.out.println(c(RED, "Simulazione interrotta."));
		} else if (!r.undelivered.isEmpty()) {
			System.out.println(c(YELLOW, "Warning: Missione terminata ma alcuni pacchi non sono stati consegnati "
					+ r.undelivered + " [CONSEGNE_INCOMPLETE]"));
		} else {
			System.out.println(c(GREEN, "Missione completata: tutti i pacchi consegnati ("
					+ last.delivered().size() + "), batteria residua " + last.battery() + "."));
		}
		return r;
	}

	// ------------------------------------------------------------------ util per i test
	/** Legge le righe "// mappa: nome.mappa" in testa a un file missione (anche piu' di una). */
	static List<String> mapsFor(File mission, File mapsDir) throws IOException {
		List<String> lines = Files.readAllLines(mission.toPath());
		List<String> maps = new java.util.ArrayList<>();
		for (String l : lines.subList(0, Math.min(8, lines.size()))) {
			String t = l.trim();
			if (t.startsWith("// mappa:")) maps.add(new File(mapsDir, t.substring(9).trim()).getPath());
		}
		if (maps.isEmpty()) maps.add(new File(mapsDir, "base.mappa").getPath());
		return maps;
	}

	static String mapFor(File mission, File mapsDir) throws IOException {
		return mapsFor(mission, mapsDir).get(0);
	}

	static List<File> list(File dir, String ext) {
		File[] fs = dir.listFiles((d, n) -> n.endsWith(ext));
		if (fs == null) return List.of();
		Arrays.sort(fs);
		return Arrays.asList(fs);
	}
}
