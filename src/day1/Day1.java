package day1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map.Entry;

import util.Day;
import util.Pair;

public class Day1 extends Day {
	private ArrayList<Pair<Integer, Integer>> occurrences;
	
	public Day1() {
		super("day1.txt");
		HashMap<Integer, Integer> entries = new HashMap<>();
		for(String line : lines) {
			int value = Integer.parseInt(line);
			if(entries.containsKey(value)) {
				entries.put(value, entries.get(value) + 1);
			} else {
				entries.put(value, 1);
			}
		}
		this.occurrences = new ArrayList<>();
		for(Entry<Integer, Integer> entry : entries.entrySet()) {
			this.occurrences.add(new Pair<>(entry.getKey(), entry.getValue()));
		}
	}
	
	public void q1() {
		Collections.sort(this.occurrences, (p1, p2) -> p2.second.compareTo(p1.second));
		System.out.println(this.occurrences.get(0).first * this.occurrences.get(1).first * this.occurrences.get(2).first);
	}
	
	public void q2() {
		Collections.sort(this.occurrences, (p1, p2) -> p1.second.compareTo(p2.second));
		System.out.println(this.occurrences.get(0).first * this.occurrences.get(1).first * this.occurrences.get(2).first);
	}
	
	public static void main(String[] args) {
		Day1 day1 = new Day1();
		day1.q1();
		day1.q2();
	}
}
