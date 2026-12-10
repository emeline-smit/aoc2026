package day5;

public class AppendInstruction extends AbstractInstruction {
	private final int digit;
	
	public AppendInstruction(int digit) {
		this.digit = digit;
	}
	
	@Override
	public int doApply(int current) {
		return 10 * current + digit;
	}
}
