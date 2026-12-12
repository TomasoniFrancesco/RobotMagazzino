package interpreterPackage;

import compilerPackage.ErrorCode;

/** Errore che ferma la simulazione: porta con se' codice e riga dell'istruzione. */
public class RobotRuntimeError extends Exception {
	public final ErrorCode code;
	public final int line;
	public final String detail;

	public RobotRuntimeError(ErrorCode code, int line, String detail) {
		super(code.message);
		this.code = code;
		this.line = line;
		this.detail = detail;
	}
}
