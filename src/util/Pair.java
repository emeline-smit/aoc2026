package util;

public class Pair<E, F> {
	public final E first;
	public final F second;
	
	public Pair(E first, F second) {
		this.first = first;
		this.second = second;
	}
	
	@Override
	public int hashCode() {
		return first.hashCode() * second.hashCode();
	}
	
	@Override
	public boolean equals(Object o) {
		if(o instanceof Pair) {
			Pair<E, F> c = (Pair<E, F>) o;
			return c.first.equals(first) && c.second.equals(second);
		}
		return false;
	}
	
	@Override
	public String toString() {
		return first.toString() + " - " + second.toString();
	}
}