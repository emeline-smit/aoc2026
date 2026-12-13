package day7;

import util.Coordinate;

public class InstructionParser {
	public static LocationInstruction parse(String instructionString) {
		String[] words = instructionString.split(" ");
		if(words[2].equals("at")) {
			String[] coordComponents = words[3].split(",");
			Coordinate coord = new Coordinate(Integer.parseInt(coordComponents[0]), Integer.parseInt(coordComponents[1]));
			return new DirectInstruction(words[0], coord);
		} else if(words[2].equals("between")) {
			return new BetweenInstruction(words[0], words[3], words[5]);
		} else {
			String[] offsetComponents = words[2].split(",");
			Coordinate offset = new Coordinate(Integer.parseInt(offsetComponents[0]), Integer.parseInt(offsetComponents[1]));
			return new OffsetInstruction(words[0], offset, words[4]);
		}
	}
}
