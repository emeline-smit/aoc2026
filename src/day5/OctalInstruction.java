package day5;

public class OctalInstruction extends AbstractInstruction {

	@Override
	public int doApply(int current) {
		String octalString = Integer.toOctalString(current);
		return Integer.parseInt(octalString);
	}
}
