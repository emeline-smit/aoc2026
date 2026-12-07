package day2;

public class Robot {
	private Waypoint current;
	
	public Robot() {
		this.current = Waypoint.R;
	}
	
	public void goTo(Waypoint wp) {
		this.current = wp;
	}
	
	public int stepsTo(Waypoint wp) {
		int minSteps = (6 + wp.mod6Value - current.mod6Value) % 6;
		return minSteps == 0 ? 6 : minSteps;
	}
}
