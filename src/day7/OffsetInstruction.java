package day7;

import java.util.HashMap;

import util.Coordinate;

public class OffsetInstruction implements LocationInstruction {
	private String to;
	private Coordinate offset;
	private String from;
	
	public OffsetInstruction(String to, Coordinate offset, String from) {
		this.to = to;
		this.offset = offset;
		this.from = from;
	}
	
	@Override
	public boolean enhance(HashMap<String, Coordinate> map) {
		boolean success = false;
		if(map.containsKey(from)) {
			success = true;
			map.put(to, map.get(from).add(offset));
		} 
		if(map.containsKey(to)) {
			success = true;
			map.put(from, map.get(to).add(offset.negated()));
		}
		return success;
	}
	
	@Override
	public String toString() {
		return to + " is " + offset + " from " + from;
	}
}
