package util;

public class Coordinate {
	public final int x, y;
	
	public Coordinate(int x, int y) {
		this.x = x; this.y = y;
	}
	
	public Coordinate add(Coordinate other) {
		return new Coordinate(x + other.x, y + other.y);
	}
	
	public Coordinate next(Direction dir) {
		return add(dir.coord);
	}
	
	public int taxicab(Coordinate other) {
		return Math.abs(x - other.x) + Math.abs(y - other.y);
	}
	
	public Coordinate negated() {
		return new Coordinate(-x, -y);
	}
	@Override
	public boolean equals(Object o) {
		if(o instanceof Coordinate) {
			Coordinate c = (Coordinate) o;
			return c.x == x && c.y == y;
		}
		return false;
	}
	
	@Override
	public int hashCode() {
		return 13 * x + 47 * y;
	}
	
	@Override
	public String toString() {
		return "(" + x + ", " + y + ")";
	}
}