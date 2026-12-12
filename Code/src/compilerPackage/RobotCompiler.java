package compilerPackage;

import java.io.IOException;

import org.antlr.runtime.ANTLRFileStream;
import org.antlr.runtime.CommonTokenStream;
import org.antlr.runtime.RecognitionException;

import interpreterPackage.Ast;
import modelPackage.Warehouse;

/** Facciata del front-end: analisi di mappa e missione. */
public final class RobotCompiler {
	private RobotCompiler() {}

	public record MapResult(Warehouse warehouse, SemanticHandler handler) {
		public boolean ok() { return warehouse != null && !handler.hasErrors(); }
	}

	public record MissionResult(Ast.Mission mission, SemanticHandler handler) {
		public boolean ok() { return mission != null && !handler.hasErrors(); }
	}

	public static MapResult compileMap(String path) throws IOException {
		SemanticHandler sh = new SemanticHandler(fileName(path));
		MapGrammarLexer lexer = new MapGrammarLexer(new ANTLRFileStream(path, "UTF-8"), sh);
		MapGrammarParser parser = new MapGrammarParser(new CommonTokenStream(lexer), sh);
		Warehouse w = null;
		try {
			w = parser.mappa();
		} catch (RecognitionException e) {
			sh.syntaxError(e, parser.getTokenNames());
		}
		return new MapResult(w, sh);
	}

	/** La missione si compila sempre rispetto a una mappa gia' valida. */
	public static MissionResult compileMission(String path, Warehouse w) throws IOException {
		SemanticHandler sh = new SemanticHandler(fileName(path));
		MissionGrammarLexer lexer = new MissionGrammarLexer(new ANTLRFileStream(path, "UTF-8"), sh);
		MissionGrammarParser parser = new MissionGrammarParser(new CommonTokenStream(lexer), sh, w);
		Ast.Mission m = null;
		try {
			m = parser.missione();
		} catch (RecognitionException e) {
			sh.syntaxError(e, parser.getTokenNames());
		}
		return new MissionResult(m, sh);
	}

	public static String fileName(String path) {
		return new java.io.File(path).getName();
	}
}
