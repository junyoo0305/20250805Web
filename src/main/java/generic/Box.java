package generic;

public class Box<E> {
	private E t;

	public void set(E t) {
		this.t = t;
	}
	
	public E get() {
		return t;
	}
	
}
