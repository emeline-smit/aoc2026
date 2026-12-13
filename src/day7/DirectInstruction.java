package day7;

import java.util.HashMap;

import util.Coordinate;

public class DirectInstruction implements LocationInstruction {
	private String name;
	private Coordinate coord;

	public DirectInstruction(String name, Coordinate coord) {
		this.name = name;
		this.coord = coord;
	}

	@Override
	public boolean enhance(HashMap<String, Coordinate> map) {
		map.put(name, coord);
		return true;
	}
	
	@Override
	public String toString() {
		return name + " is at " + coord;
	}
}
