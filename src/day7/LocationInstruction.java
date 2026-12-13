package day7;

import java.util.HashMap;

import util.Coordinate;

public interface LocationInstruction {
	boolean enhance(HashMap<String, Coordinate> map);
}
