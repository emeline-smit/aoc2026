package util;

import java.util.ArrayList;

public abstract class Day {
	protected ArrayList<String> lines;
	
	public Day() {
		throw new IllegalArgumentException();
	}
	
	public Day(String filename) {
		try {
			lines = InputReader.read(filename);
		} catch(Exception e) {
			System.out.println(e.getMessage());
		};
	}
}