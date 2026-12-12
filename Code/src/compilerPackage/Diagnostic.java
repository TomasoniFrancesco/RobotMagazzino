package compilerPackage;

/** Un errore o warning con la sua posizione nel sorgente. */
public record Diagnostic(ErrorCode code, String file, int line, int col, String detail) {
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder(code.category());
		if (line > 0) {
			sb.append(" in ").append(file).append(" riga ").append(line);
			if (col > 0) sb.append(", col ").append(col);
		} else if (file != null) {
			sb.append(" in ").append(file);
		}
		sb.append(": ").append(code.message);
		if (detail != null && !detail.isEmpty()) sb.append(" (").append(detail).append(")");
		sb.append(" [").append(code.name()).append("]");
		return sb.toString();
	}
}
