package interpreterPackage;

import java.util.List;
import java.util.Map;

import modelPackage.Direction;
import modelPackage.Position;

/**
 * Fotografia dello stato dopo un'azione. La sequenza di snapshot e' cio' che
 * la GUI mostrera' passo dopo passo.
 */
public record Snapshot(int step, int line, String action, Position robot, Direction dir,
		int battery, int load, List<String> carried, Map<String, Position> parcelsOnFloor,
		List<String> delivered) {
}
