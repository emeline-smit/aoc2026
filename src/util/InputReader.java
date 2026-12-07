package util;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class InputReader {
	public static ArrayList<String> read(String filename) throws FileNotFoundException {
		Scanner sc = new Scanner(new File(filename));
		ArrayList<String> result = new ArrayList<>();
		while(sc.hasNext()) {
			result.add(sc.nextLine());
		}
		sc.close();
		return result;
	}
}