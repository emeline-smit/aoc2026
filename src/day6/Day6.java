package day6;

import java.util.HashMap;

import util.Coordinate;
import util.Day;

public class Day6 extends Day {
	public Day6() {
		super("day6.txt");
	}
	
	public void q1() {
		Graph graph = new Graph();
		for(String line : lines) {
			String[] parts = line.split("-");
			int from = Integer.parseInt(parts[0]);
			for(String toS : parts[1].split(",")) {
				int to = Integer.parseInt(toS);
				graph.connect(from, to);
			}
		}
		System.out.println(graph.center());
	}
	
	public void q2() {
		Graph graph = new Graph();
		for(String line : lines) {
			String[] parts = line.split("-");
			int from = Integer.parseInt(parts[0]);
			for(String toS : parts[1].split(",")) {
				int to = Integer.parseInt(toS);
				graph.connect(from, to);
			}
		}
		HashMap<Integer, Coordinate> grid = graph.asGrid();
		System.out.println(grid.get(1));
		System.out.println(grid.get(2));
		System.out.println(grid.get(3));
		System.out.println(grid.get(2026));
		
		// rest is pen and paper: for example
		// 1 = (36, 13), 2 = (7, 31), 3 = (31, 4) should go to resp.
		//     (47, 30),     (29, 59),    (56, 35)
		// done by (x, y) -> (60 - y, 66 - x)
		
		// 2026 = (13, 32) -> (28, 53)
	}
	
	public static void main() {
		Day6 day6 = new Day6();
		//day6.q1();
		day6.q2();
	}
}
