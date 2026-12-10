package day5;

public class DivideInstruction extends AbstractInstruction {
	private final int digit;
	
	public DivideInstruction(int digit) {
		this.digit = digit;
	}
	
	@Override
	public int doApply(int current) {
		return current / digit;
	}
}
