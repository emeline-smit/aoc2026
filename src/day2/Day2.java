package day2;

import util.Day;

public class Day2 extends Day {
	public Day2() {
		super("day2.txt");
	}
	
	public void q1() {
		String itinerary = lines.get(0);
		Robot robot = new Robot();
		int pathLength = 0;
		for(int i = 0; i < itinerary.length(); i++) {
			Waypoint nextStop = Waypoint.fromChar(itinerary.charAt(i));
			pathLength += robot.stepsTo(nextStop);
			robot.goTo(nextStop);
		}
		System.out.println(pathLength);
	}
	
	public void q2() {
		System.out.println(6 * lines.get(0).length() - 5);
	}
	
	public static void main(String[] args) {
		Day2 day2 = new Day2();
		day2.q1();
		day2.q2();
	}
}
