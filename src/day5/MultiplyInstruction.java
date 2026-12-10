package day5;

public class MultiplyInstruction extends AbstractInstruction {
	private final int digit;
	
	public MultiplyInstruction(int digit) {
		this.digit = digit;
	}
	
	@Override
	public int doApply(int current) {
		return current * digit;
	}
}
