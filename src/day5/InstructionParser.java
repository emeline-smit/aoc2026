package day5;

public class InstructionParser {
	public static Instruction fromString(String instructionString) {
		if (instructionString.equals("[oct]")) {
			return new OctalInstruction();
		} else if (instructionString.equals("[bksp]")) {
			return new BackspaceInstruction();
		} else if (instructionString.length() == 3) {
			return new AppendInstruction(Character.digit(instructionString.charAt(1), 10));
		} else if (instructionString.length() == 6) {
			return new ReplaceInstruction(instructionString.charAt(1), instructionString.charAt(4));
		} else {
			int digit = Character.digit(instructionString.charAt(2), 10);
			if (instructionString.charAt(1) == '*') {
				return new MultiplyInstruction(digit);
			} else if (instructionString.charAt(1) == '/') {
				return new DivideInstruction(digit);
			} else {
				return null;
			}
		} 
	}
}
