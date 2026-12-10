package day4;

import java.util.HashSet;

import util.Day;

public class Day4 extends Day {
	public Day4() {
		super("day4.txt");
	}

	public void q1() {
		int result = 0;
		for(String barcode : lines) {
			result += requiredInstructions(barcode);
		}
		System.out.println(result);
	}
	
	public void q2() {
		String longBarcode = "";
		for(String line : lines) {
			longBarcode += line;
		}
		System.out.println(requiredInstructions(longBarcode));
	}

	private int requiredInstructions(String barcode) {
		int result = -1;
		for (int i = 1; i <= barcode.length(); i++) {
			boolean isValid = true;
			for (int j = 0; j < i; j++) {
				HashSet<Character> chars = new HashSet<>();
				for (int k = 0; j + k * i < barcode.length(); k++) {
					if (barcode.charAt(j + k * i) != '?') {
						chars.add(barcode.charAt(j + k * i));
					}
				}
				if (chars.size() > 1) {
					isValid = false;
				}
			}
			if (isValid) {
				result = i;
				break;
			}
		}
		return result;
	}
	
	public static void main(String[] args) {
		Day4 day4 = new Day4();
		day4.q1();
		day4.q2();
	}
}
