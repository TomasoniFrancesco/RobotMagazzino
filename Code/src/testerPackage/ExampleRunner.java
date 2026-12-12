package testerPackage;

import java.io.File;
import java.io.IOException;
import java.util.List;

import compilerPackage.Diagnostic;
import compilerPackage.RobotCompiler;
import compilerPackage.RobotCompiler.MapResult;
import compilerPackage.RobotCompiler.MissionResult;
import interpreterPackage.Interpreter;

/**
 * Collaudo automatico: ogni file di esempio dichiara nel nome l'esito atteso.
 *   mappe/*.mappa, missioni/*.missione   -> nessun errore, missione completata
 *   err_CODICE.*                         -> il primo errore deve essere CODICE
 *   warn_CODICE.*                        -> nessun errore e almeno il warning CODICE
 */
public final class ExampleRunner {
	private ExampleRunner() {}

	private static int pass, fail;

	public static boolean runAll(String root) throws IOException {
		File r = new File(root);
		File maps = new File(r, "mappe");
		pass = fail = 0;

		System.out.println("== Mappe valide");
		for (File f : Main.list(maps, ".mappa")) {
			MapResult mr = RobotCompiler.compileMap(f.getPath());
			report(f, mr.ok(), "nessun errore", first(mr.handler().getErrors()));
		}

		System.out.println("== Missioni valide (devono completare tutte le consegne)");
		for (File f : Main.list(new File(r, "missioni"), ".missione")) {
			for (String map : Main.mapsFor(f, maps)) {
			MapResult mr = RobotCompiler.compileMap(map);
			MissionResult res = RobotCompiler.compileMission(f.getPath(), mr.warehouse());
			if (!res.ok()) { report(f, false, "completata", first(res.handler().getErrors())); continue; }
			Interpreter.Result ir = new Interpreter(mr.warehouse()).run(res.mission());
			String got = ir.error != null ? ir.error.code.name()
					: ir.undelivered.isEmpty() ? "completata" : "CONSEGNE_INCOMPLETE " + ir.undelivered;
			report(f, ir.success(), "completata [" + new File(map).getName() + "]", got);
			}
		}

		System.out.println("== Errori nel file mappa");
		for (File f : Main.list(new File(r, "errori_mappa"), ".mappa")) {
			MapResult mr = RobotCompiler.compileMap(f.getPath());
			check(f, mr.handler().getErrors(), mr.handler().getWarnings(), null);
		}

		System.out.println("== Errori statici nella missione");
		for (File f : Main.list(new File(r, "errori_missione"), ".missione")) {
			MapResult mr = RobotCompiler.compileMap(Main.mapFor(f, maps));
			MissionResult res = RobotCompiler.compileMission(f.getPath(), mr.warehouse());
			check(f, res.handler().getErrors(), res.handler().getWarnings(), null);
		}

		System.out.println("== Errori a runtime (simulazione)");
		for (File f : Main.list(new File(r, "errori_runtime"), ".missione")) {
			MapResult mr = RobotCompiler.compileMap(Main.mapFor(f, maps));
			MissionResult res = RobotCompiler.compileMission(f.getPath(), mr.warehouse());
			if (!res.ok()) { check(f, res.handler().getErrors(), List.of(), null); continue; }
			Interpreter.Result ir = new Interpreter(mr.warehouse()).run(res.mission());
			String rt = ir.error != null ? ir.error.code.name()
					: ir.undelivered.isEmpty() ? null : "CONSEGNE_INCOMPLETE";
			check(f, List.of(), List.of(), rt);
			if (ir.error != null && rt.equals(f.getName().replaceAll("^err_|\\.missione$", "")))
				System.out.println("        Errore a runtime in riga " + ir.error.line + ": " + ir.error.code.message
						+ " (" + ir.error.detail + ")");
		}

		System.out.printf("%n%d superati, %d falliti%n", pass, fail);
		return fail == 0;
	}

	private static String first(List<Diagnostic> l) {
		return l.isEmpty() ? "nessun errore" : l.get(0).code().name();
	}

	private static void check(File f, List<Diagnostic> errors, List<Diagnostic> warnings, String runtime) {
		String name = f.getName().substring(0, f.getName().lastIndexOf('.'));
		boolean warn = name.startsWith("warn_");
		String expected = name.substring(name.indexOf('_') + 1);
		String got;
		boolean ok;
		if (runtime != null || (errors.isEmpty() && warnings.isEmpty() && !warn)) {
			got = runtime == null ? "nessun errore" : runtime;
			ok = expected.equals(runtime);
		} else if (warn) {
			got = errors.isEmpty() ? warnings.stream().map(d -> d.code().name()).toList().toString() : first(errors);
			ok = errors.isEmpty() && warnings.stream().anyMatch(d -> d.code().name().equals(expected));
		} else {
			got = first(errors);
			ok = got.equals(expected);
		}
		report(f, ok, expected, got);
		if (ok && !errors.isEmpty()) System.out.println("        " + errors.get(0));
		if (ok && warn) warnings.stream().filter(d -> d.code().name().equals(expected)).findFirst()
				.ifPresent(d -> System.out.println("        " + d));
	}

	private static void report(File f, boolean ok, String expected, String got) {
		if (ok) pass++; else fail++;
		System.out.printf("  %s %-38s atteso: %-26s ottenuto: %s%n", ok ? "OK  " : "FAIL", f.getName(), expected, got);
	}
}
