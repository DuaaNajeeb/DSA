package data;

public class CursorNode<T extends Comparable<T>> implements Comparable<Node> {

	private int next;
	private T data;

	public CursorNode(T data, int next) {
		this.next = next;
		this.data = data;

	}

	public int getNext() {
		return next;
	}

	public void setNext(int next) {
		this.next = next;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}

	@Override
	public String toString() {
		return "CursorNode  data :  " + data + " next : " + next;
	}

	@Override
	public int compareTo(Node o) {
		// TODO Auto-generated method stub
		return 0;
	}

}
