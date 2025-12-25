package data;

public class LinkedList<T extends Comparable<T>> {
	private Node<T> head;

	public void addFirst(T data) {
		Node newNode = new Node(data);
		if (head == null) {
			head = newNode;

		} else {

			newNode.setNext(head);
			head = newNode;

		}

	}
	
	public boolean isEmpty() {
		return head==null;
	}
	
	
	public T getFirst() {
		if(isEmpty()) {
			return null;
			
		}
		return head.getData();
	}

	public void clear() {
		head=null;
	}
	
	public T deleteFirst() {
		if(isEmpty()) {
			return null;
			
		}
		T data=head.getData();
		head=head.getNext();
		return data;
		
	}
	
	
	
	public void print() {
		Node current = head;
		System.out.print("head -> ");

		while (current != null) {

			System.out.print(current.getData() + "  -> ");
			current = current.getNext();

		}
		System.out.print("null ");
	}

	public void addlast(T data) {
		Node current = head;

		while (current.getNext() != null) {
			current = current.getNext();

		}
		Node newNode = new Node(data);

		current.setNext(newNode);

	}

	public boolean search(T data) {
		Node result = new Node(data);
		Node current = head;

		if (head == null) {
			return false;

		}

		while (current != null) {
			if (current.getData().equals(data)) {

				return true;
			}
			current = current.getNext();

		}
		return false;

	}

	public boolean delete(T data) {

		if (head == null) { // if the list i empty
			return false;
		}
		if (head.getData().equals(data)) { // if the data first item in the list
			head = head.getNext();

			return true;
		}

		Node current = head;

		while (current.getNext() != null) {
			if (current.getNext().getData().equals(data)) {
				current.setNext(current.getNext().getNext());
				return true;

			}
			current = current.getNext();

		}
		return false;

	}

	public void insertSorted(T data) {
		Node newNode = new Node(data);

		if (head == null) {
			head = newNode;
			return;

		}

		if (head.getData().compareTo(data) > 0) {
			newNode.setNext(head);
			head = newNode;
			return;
		}

		Node current = head;
		while (current.getNext() != null && current.getNext().getData().compareTo(data) < 0) {
			current = current.getNext();

		}
		newNode.setNext(current.getNext());
		current.setNext(newNode);

	}

	// merge between 2 sorted linkd list
	public void margeLinkedList(LinkedList<T> list1, LinkedList<T> list2) {

		if (list1.head == null) { // اذا كانت الليست الاولى فاضية و انا من الاصل دعمل السورت عليها بخلي الهيد تبع
									// الفاضية ياشر على الليست الثانية و عشان ما يصير عندي تو هيد ياشرو على نفس
									// الليست بخلي الهيد تبع الليست الثانية الاصلي ياشر على نل
			list1.head = list2.head;
			list2.head = null;
			return;

		}
		if (list2.head == null) {
			return;

		}

		Node dummy = new Node(null);

		Node current = dummy;

		// بعرف مؤشريين كل واحد فيهم باشر علي الهيد تبعت كل ليست
		Node l1 = list1.head;
		Node l2 = list2.head;

		while (l1 != null && l2 != null) {

			if (l1.getData().compareTo(l2.getData()) <= 0) {
				current.setNext(l1);
				l1 = l1.getNext();
			} else {
				current.setNext(l2);
				l2 = l2.getNext();
			}
			current = current.getNext();

		}

		if (l1 != null) {
			current.setNext(l1);

		} else {
			current.setNext(l2);

		}

	}

	public void printBack(T data) {
		if (head == null) { // اذا الليست فاضية
			System.out.println();
			return;

		} else {
			reverse(head, data);
		}

	}

	private void reverse(Node head, T data) {
		if (head == null) {// الليست خلصت
			System.out.println();
			return;

		}

		reverse(head.getNext(), data);
		System.out.print(head.getData() + "  ");

	}

}
