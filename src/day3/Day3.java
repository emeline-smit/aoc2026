package day3;

import util.Day;

public class Day3 extends Day {
	public Day3() {
		super("day3.txt");
	}

	public void q1() {
		int squares = 0;
		for (int i = 0; i < lines.size(); i++) {
			String line = lines.get(i);
			for (int j = 0; j < line.length(); j++) {
				char topLeft = line.charAt(j);
				if (topLeft == '.') {
					continue;
				}
				int maxSquareSize = Math.min(lines.size() - 1 - i, line.length() - 1 - j);
				for (int k = 1; k <= maxSquareSize; k++) {
					if (line.charAt(j + k) == '#' && lines.get(i + k).charAt(j) == '#'
							&& lines.get(i + k).charAt(j + k) == '#') {
						squares++;
					}
				}
			}
		}
		System.out.println(squares);
	}

	public void q2() {
		int squares = 0;
		for (int i = 0; i < lines.size(); i++) {
			String line = lines.get(i);
			for (int j = 0; j < line.length(); j++) {
				char topLeft = line.charAt(j);
				if (topLeft == '.') {
					continue;
				}
				for (int k = 0; k <= i; k++) {
					for (int l = 1; l <= line.length() - 1 - j; l++) {
						if (k == 0 && l == 0) {
							continue;
						}
						if(j + k + l >= line.length() || i + l >= lines.size()) {
							break;
						}
						if(lines.get(i - k).charAt(j + l) == '#' &&
								lines.get(i - k + l).charAt(j + k + l) == '#' &&
								lines.get(i + l).charAt(j + k) == '#') {
							squares++;
						}
					}
				}
			}
		}
		System.out.println(squares);
	}

	public static void main(String[] args) {
		Day3 day3 = new Day3();
		day3.q1();
		day3.q2();
	}
}
