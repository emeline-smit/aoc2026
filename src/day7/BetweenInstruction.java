package day7;

import java.util.HashMap;

import util.Coordinate;

public class BetweenInstruction implements LocationInstruction {
	private String mid;
	private String from;
	private String to;

	public BetweenInstruction(String mid, String from, String to) {
		this.mid = mid;
		this.from = from;
		this.to = to;
	}

	@Override
	public boolean enhance(HashMap<String, Coordinate> map) {
		boolean success = false;
		if (map.containsKey(from) && map.containsKey(to)) {
			Coordinate fromC = map.get(from);
			Coordinate toC = map.get(to);
			Coordinate between = new Coordinate((fromC.x + toC.x) / 2, (fromC.y + toC.y) / 2);
			map.put(mid, between);
			success = true;
		} 
		if (map.containsKey(from) && map.containsKey(mid)) {
			Coordinate fromC = map.get(from);
			Coordinate midC = map.get(mid);
			Coordinate diff = midC.add(fromC.negated());
			map.put(to, midC.add(diff));
			success = true;
		} 
		if (map.containsKey(to) && map.containsKey(mid)) {
			Coordinate toC = map.get(to);
			Coordinate midC = map.get(mid);
			Coordinate diff = midC.add(toC.negated());
			map.put(from, midC.add(diff));
			success = true;
		}
		return success;
	}

	@Override
	public String toString() {
		return mid + " between " + from + " and " + to;
	}
}
