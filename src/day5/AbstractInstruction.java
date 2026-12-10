package day5;

public abstract class AbstractInstruction implements Instruction {

	@Override
	public int apply(int current) {
		int result = doApply(current);
		return result <= 9999 ? result : current;
	}
	
	protected abstract int doApply(int current);
}
