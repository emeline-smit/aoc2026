package day6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map.Entry;

import util.Coordinate;

public class Graph {
	private HashMap<Integer, ArrayList<Integer>> connections;

	public Graph() {
		this.connections = new HashMap<>();
	}

	public void connect(int from, int to) {
		if (!connections.containsKey(from)) {
			connections.put(from, new ArrayList<>());
		}
		if (!connections.containsKey(to)) {
			connections.put(to, new ArrayList<>());
		}
		connections.get(from).add(to);
		connections.get(to).add(from);
	}

	public int center() {
		HashMap<Integer, Integer> distances = new HashMap<>();
		for (Entry<Integer, ArrayList<Integer>> entry : connections.entrySet()) {
			if (entry.getValue().size() != 4) {
				distances.put(entry.getKey(), 0);
			}
		}
		int currentMaxDistance = 0;
		while (distances.size() < connections.size()) {
			ArrayList<Integer> reachables = new ArrayList<>();
			for (int from : distances.keySet()) {
				if (distances.get(from) != currentMaxDistance) {
					continue;
				}
				for (int to : connections.get(from)) {
					if (!distances.containsKey(to)) {
						reachables.add(to);
					}
				}
			}
			for (int to : reachables) {
				distances.put(to, currentMaxDistance + 1);
			}
			currentMaxDistance++;
		}
		for (int key : distances.keySet()) {
			if (distances.get(key) == currentMaxDistance) {
				return key;
			}
		}
		return -1;
	}

	public HashMap<Integer, Coordinate> asGrid() {
		HashMap<Integer, Coordinate> result = new HashMap<>();
		// build first line
		int topLeft = -1;
		for (int key : connections.keySet()) {
			if (connections.get(key).size() == 2) {
				topLeft = key;
				break;
			}
		}
		result.put(topLeft, new Coordinate(0, 0));
		int currentNode = topLeft;
		int currentY = 0;
		while (true) {
			boolean cornerFound = false;
			ArrayList<Integer> neighbours = connections.get(currentNode);
			for (int next : neighbours) {
				if (result.containsKey(next)) {
					continue;
				}
				if (connections.get(next).size() < 4) {
					currentNode = next;
					currentY++;
					result.put(currentNode, new Coordinate(0, currentY));
					if (connections.get(currentNode).size() == 2) {
						cornerFound = true;
					}
					break;
				}
			}
			if (cornerFound) {
				break;
			}
		}
		// next rows: start below topLeft, continue taking the only neighbour with
		// another existing neighbour in result
		// continue until degree 3 node found
		int currentX = 1;
		while (true) {
			currentY = 0;
			int nextTopLeft = -1;
			for (int next : connections.get(topLeft)) {
				if (!result.containsKey(next)) {
					nextTopLeft = next;
				}
			}
			topLeft = nextTopLeft;
			currentNode = topLeft;
			result.put(topLeft, new Coordinate(currentX, currentY));
			while (true) {
				boolean edgeFound = false;
				ArrayList<Integer> neighbours = connections.get(currentNode);
				for(int next : neighbours) {
					if(result.containsKey(next)) {
						continue;
					}
					// check whether it borders an existing node
					int count = 0;
					for(int previous : connections.get(next)) {
						if(result.containsKey(previous)) {
							count++;
						}
					}
					if(count == 2) {
						if(connections.get(currentNode).size() > connections.get(next).size()) {
							edgeFound = true;
						}
						currentNode = next;
						currentY++;
						result.put(currentNode, new Coordinate(currentX, currentY));
						break;
					}
				}
				if(edgeFound) {
					currentX++;
					break;
				}
			}
			if(result.size() == connections.size()) {
				break;
			}
		}
		return result;
	}

	@Override
	public String toString() {
		return connections.toString();
	}
}
