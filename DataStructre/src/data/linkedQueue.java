package data;

public class linkedQueue<T extends Comparable<T>> {
	private Node<T> first;
	private Node<T> last;

	public boolean isEmpty() {
		return (first == null) && (last == null);
	}

	public void clear() {
		first = null;
		last = null;
	}

	public void enqueue(T data) {
		Node<T> newNode = new Node<T>(data);
		if (isEmpty())
			first = newNode;
		else
			last.setNext(newNode);

		last = newNode;
	}

	public T getFront() {
		if (!isEmpty())
			return first.getData();
		return null;
	}

	public T dequeue() {
		T front = getFront();
		if (!isEmpty())
			first = first.getNext();
		if (first == null)
			last = null;
		return front;
	}
	
//	public T dequeue() {
//		T front =getFront();
//		if(!isEmpty()) {
//			first=first.getNext();
//			if(first==null) {
//				last=null;
//				
//			}
//			
//		}
//	}

}
