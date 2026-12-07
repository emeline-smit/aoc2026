package util;

public enum Direction {
	LEFT(new Coordinate(0, -1)),
	RIGHT(new Coordinate(0, 1)),
	UP(new Coordinate(-1, 0)),
	DOWN(new Coordinate(1, 0)),
	UPLEFT(UP.coord.add(LEFT.coord)),
	UPRIGHT(UP.coord.add(RIGHT.coord)),
	DOWNLEFT(DOWN.coord.add(LEFT.coord)),
	DOWNRIGHT(DOWN.coord.add(RIGHT.coord));
	
	public final Coordinate coord;

	private Direction(Coordinate coord) {
		this.coord = coord;
	}
	
	public int x() {
		return coord.x;
	}
	
	public int y() {
		return coord.y;
	}
	
	public Direction inverse() {
		return this == DOWN ? UP :
			this == UP ? DOWN :
				this == LEFT ? RIGHT : LEFT;
	}
	
	public static Direction parse(char c) {
		return c == 'U' ? UP :
			c == 'D' ? DOWN :
				c == 'L' ? LEFT : 
					c == 'R' ? RIGHT : null;
	}
	
	public static Direction to(Coordinate start, Coordinate end) {
		int dx = end.x - start.x;
		int dy = end.y - start.y;
		return dx > 0 ? RIGHT : dx < 0 ? LEFT : dy > 0 ? DOWN : dy < 0 ? UP : null;
	}
	
	public static Direction[] diagonals() {
		return new Direction[] {UPLEFT, UPRIGHT, DOWNLEFT, DOWNRIGHT};
	}
	
	public static Direction[] orthogonals() {
		return new Direction[] {UP, RIGHT, DOWN, LEFT};
	}
}