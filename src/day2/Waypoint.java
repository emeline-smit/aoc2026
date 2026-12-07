package day2;

import java.util.HashMap;

public enum Waypoint {
	R(0), O(1), Y(2), G(3), B(4), V(5);

	private static HashMap<Character, Waypoint> charMap;
	static {
		Waypoint.charMap = new HashMap<>();
		Waypoint.charMap.put('r', R);
		Waypoint.charMap.put('o', O);
		Waypoint.charMap.put('y', Y);
		Waypoint.charMap.put('g', G);
		Waypoint.charMap.put('b', B);
		Waypoint.charMap.put('v', V);
	}
	
	public int mod6Value;

	private Waypoint(int mod6Value) {
		this.mod6Value = mod6Value;
	}
	
	public static Waypoint fromChar(char c) {
		return Waypoint.charMap.get(c);
	}
}
