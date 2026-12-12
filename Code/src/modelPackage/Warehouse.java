package modelPackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Modello statico del magazzino, costruito dal file mappa.
 * Lo stato che cambia durante la simulazione vive nell'interprete.
 */
public class Warehouse {
	private final String name;
	private final int width, height;
	private final boolean[][] obstacle;
	private final boolean[][] station;
	private final Map<String, Position> deliveries = new LinkedHashMap<>();
	private final Map<String, ParcelSpec> parcels = new LinkedHashMap<>();
	private RobotSpec robot;

	public Warehouse(String name, int width, int height) {
		this.name = name;
		this.width = width;
		this.height = height;
		this.obstacle = new boolean[width][height];
		this.station = new boolean[width][height];
	}

	public boolean inside(Position p) {
		return p.x() >= 0 && p.y() >= 0 && p.x() < width && p.y() < height;
	}

	public boolean isObstacle(Position p) {
		return inside(p) && obstacle[p.x()][p.y()];
	}

	public boolean isStation(Position p) {
		return inside(p) && station[p.x()][p.y()];
	}

	/** Restituisce l'id della consegna in p, o null. */
	public String deliveryAt(Position p) {
		for (Map.Entry<String, Position> e : deliveries.entrySet())
			if (e.getValue().equals(p))
				return e.getKey();
		return null;
	}

	public void addObstacle(Position p) { obstacle[p.x()][p.y()] = true; }
	public void addStation(Position p) { station[p.x()][p.y()] = true; }
	public void addDelivery(String id, Position p) { deliveries.put(id, p); }
	public void addParcel(ParcelSpec p) { parcels.put(p.id(), p); }
	public void setRobot(RobotSpec r) { robot = r; }

	public String getName() { return name; }
	public int getWidth() { return width; }
	public int getHeight() { return height; }
	public RobotSpec getRobot() { return robot; }
	public Map<String, Position> getDeliveries() { return Collections.unmodifiableMap(deliveries); }
	public Map<String, ParcelSpec> getParcels() { return Collections.unmodifiableMap(parcels); }

	public boolean hasStations() {
		for (boolean[] col : station)
			for (boolean b : col)
				if (b) return true;
		return false;
	}
}
