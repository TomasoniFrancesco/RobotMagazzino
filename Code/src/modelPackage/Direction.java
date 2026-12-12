package modelPackage;

/** Le quattro direzioni cardinali. Convenzione: y cresce verso SUD (riga 0 in alto). */
public enum Direction {
	NORD(0, -1), EST(1, 0), SUD(0, 1), OVEST(-1, 0);

	public final int dx, dy;

	Direction(int dx, int dy) {
		this.dx = dx;
		this.dy = dy;
	}

	public Direction destra() {
		return values()[(ordinal() + 1) % 4];
	}

	public Direction sinistra() {
		return values()[(ordinal() + 3) % 4];
	}

	public static Direction fromText(String s) {
		return valueOf(s.toUpperCase());
	}

	public char arrow() {
		return switch (this) {
			case NORD -> '^';
			case EST -> '>';
			case SUD -> 'v';
			case OVEST -> '<';
		};
	}

	public String nome() {
		return name().toLowerCase();
	}
}
