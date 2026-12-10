package day5;

public class ReplaceInstruction extends AbstractInstruction {
	private final char from, to;
	
	public ReplaceInstruction(char from, char to) {
		this.from = from;
		this.to = to;
	}
	
	@Override
	public int doApply(int current) {
		String currentString = Integer.toString(current);
		return Integer.parseInt(currentString.replace(from, to));
	}
}
