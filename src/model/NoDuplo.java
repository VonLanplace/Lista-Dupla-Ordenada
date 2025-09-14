package model;

public class NoDuplo<T> {
	private NoDuplo<T> previous;
	private T content;
	private NoDuplo<T> next;

	public NoDuplo(NoDuplo<T> previous, T content, NoDuplo<T> next) {
		this.previous = previous;
		this.content = content;
		this.next = next;
	}

	public NoDuplo(T content) {
		this(null, content, null);
	}

	public NoDuplo(NoDuplo<T> previous, T content) {
		this(previous, content, null);
	}

	public NoDuplo(T content, NoDuplo<T> next) {
		this(null, content, next);
	}

	public void setPrevious(NoDuplo<T> previous) {
		this.previous = previous;
	}

	public NoDuplo<T> getPrevious() {
		return previous;
	}

	public void setContent(T content) {
		this.content = content;
	}

	public T getContent() {
		return content;
	}

	public void setNext(NoDuplo<T> next) {
		this.next = next;
	}

	public NoDuplo<T> getNext() {
		return next;
	}

	@Override
	public String toString() {
		if (this.content != null) {
			return content.toString();
		} else {
			return null;
		}
	}

}
