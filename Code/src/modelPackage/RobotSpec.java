package modelPackage;

/** Robot come descritto nel file mappa (stato iniziale). */
public record RobotSpec(String id, Position start, Direction direction, int battery, int capacity) {
}
