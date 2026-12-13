package day7;

import java.util.ArrayList;
import java.util.HashMap;

import util.Coordinate;
import util.Day;

public class Day7 extends Day {
	public Day7() {
		super("day7.txt");
	}

	public void q1() {
		System.out.println(locations().get("SHOVEL"));
	}

	private HashMap<String, Coordinate> locations() {
		ArrayList<LocationInstruction> instructions = new ArrayList<>();
		for (String line : lines) {
			instructions.add(InstructionParser.parse(line));
		}
		HashMap<String, Coordinate> locations = new HashMap<>();
		while (true) {
			int currentSize = locations.size();
			for (LocationInstruction instruction : instructions) {
				instruction.enhance(locations);
			}
			if (currentSize == locations.size()) {
				break;
			}
		}
		return locations;
	}

	public static void main(String[] args) {
		Day7 day7 = new Day7();
		day7.q1();
	}
}
