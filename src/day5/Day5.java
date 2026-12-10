package day5;

import java.util.ArrayList;

import util.Day;

public class Day5 extends Day {
	public Day5() {
		super("day5.txt");
	}

	public void q1() {
		ArrayList<Instruction> instructions = new ArrayList<>();
		for (String instructionString : lines.get(0).split(" ")) {
			instructions.add(InstructionParser.fromString(instructionString));
		}
		int sum = 0;
		for (int number : new Microwave(instructions).getReachableInts(3)) {
			sum += number;
		}
		System.out.println(sum);
	}
	
	public void q2() {
		ArrayList<Instruction> instructions = new ArrayList<>();
		for (String instructionString : lines.get(0).split(" ")) {
			instructions.add(InstructionParser.fromString(instructionString));
		}
		int sum = 0;
		for (int number : new Microwave(instructions).getAllReachableInts()) {
			sum += number;
		}
		System.out.println(sum);
	}
	
	public static void main(String[] args) {
		Day5 day5 = new Day5();
		day5.q1();
		day5.q2();
	}
}
