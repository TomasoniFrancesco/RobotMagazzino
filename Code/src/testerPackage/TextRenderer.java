package testerPackage;

import java.util.Map;

import interpreterPackage.Snapshot;
import modelPackage.ParcelSpec;
import modelPackage.Position;
import modelPackage.Warehouse;

/** Disegno ASCII della mappa: anteprima testuale di cio' che mostrera' la GUI. */
public final class TextRenderer {
	private TextRenderer() {}

	public static final String LEGENDA =
			"Legenda: ^ > v < robot   # ostacolo   + ricarica   D consegna   p pacco   . libero";

	public static String render(Warehouse w, Snapshot s) {
		StringBuilder sb = new StringBuilder("     ");
		for (int x = 0; x < w.getWidth(); x++) sb.append(x % 10).append(' ');
		sb.append('\n');
		for (int y = 0; y < w.getHeight(); y++) {
			sb.append(String.format("%3d  ", y));
			for (int x = 0; x < w.getWidth(); x++) {
				Position p = new Position(x, y);
				char c = '.';
				if (w.isObstacle(p)) c = '#';
				else if (w.isStation(p)) c = '+';
				else if (w.deliveryAt(p) != null) c = 'D';
				if (s != null) {
					for (Map.Entry<String, Position> e : s.parcelsOnFloor().entrySet())
						if (e.getValue().equals(p) && !s.delivered().contains(e.getKey())) c = 'p';
					if (s.robot().equals(p)) c = s.dir().arrow();
				} else {
					for (ParcelSpec ps : w.getParcels().values()) if (ps.start().equals(p)) c = 'p';
					if (w.getRobot() != null && w.getRobot().start().equals(p)) c = w.getRobot().direction().arrow();
				}
				sb.append(c).append(' ');
			}
			sb.append('\n');
		}
		return sb.toString();
	}
}
