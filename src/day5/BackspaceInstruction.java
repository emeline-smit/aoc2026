package day5;

public class BackspaceInstruction extends AbstractInstruction {

	@Override
	public int doApply(int current) {
		return current / 10;
	}
}
