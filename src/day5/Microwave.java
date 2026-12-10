package day5;

import java.util.ArrayList;
import java.util.HashSet;

public class Microwave {
	private ArrayList<Instruction> instructions;

	public Microwave(ArrayList<Instruction> instructions) {
		this.instructions = instructions;
	}

	public HashSet<Integer> getReachableInts(int steps) {
		HashSet<Integer> reachableInts = new HashSet<>();
		reachableInts.add(0);
		for (int i = 0; i < steps; i++) {
			reachableInts.addAll(step(reachableInts));
		}
		return reachableInts;
	}

	public HashSet<Integer> getAllReachableInts() {
		HashSet<Integer> reachableInts = new HashSet<>();
		reachableInts.add(0);
		while (true) {
			int size = reachableInts.size();
			reachableInts.addAll(step(reachableInts));
			if (size == reachableInts.size()) {
				break;
			}
		}
		return reachableInts;
	}

	private HashSet<Integer> step(HashSet<Integer> reachableInts) {
		// return all integers reachable from a number in reachableInts using 1
		// instruction
		HashSet<Integer> result = new HashSet<>();
		for (int current : reachableInts) {
			for (Instruction instruction : instructions) {
				result.add(instruction.apply(current));
			}
		}
		return result;
	}
}
