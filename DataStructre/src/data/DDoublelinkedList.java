package data;

public class DDoublelinkedList<T extends Comparable<T>> {

	private Node dummy = new Node(null);
	private Node head = dummy;

	public void insertFirts(T data) {
		Node newNode = new Node(data);

		if (dummy.getNext() == null) {// if the dummy list is empty and refere to null 
			dummy.setNext(newNode);
			newNode.setPrev(dummy);
			System.out.println("fjrh");
			return;

		}
		// اول اشي ما بصيب البوينتر يلي بالليست الاساسية عشان ما تفلت بشبك النود الجديدة بينهم بعدها بغير في بوينتر يلي بالسلسلة الاساسية و كل اشي بنحل بالرسمم 
		newNode.setNext(dummy.getNext()); 
		newNode.setPrev(dummy);

		dummy.getNext().setPrev(newNode);

		dummy.setNext(newNode);

	}

	public void printFront() { //  بعرف كارينت بخليه ياشر علد الدامي و ببلس احرك فيهم على كل نود لاخر اشي 

		Node current = dummy;
		System.out.print("Head -> Dummy  -> ");

		while (current.getNext() != null) {
			System.out.print(current.getNext().getData() + " -> ");
			current = current.getNext();

		}
		System.out.println(" null");

	}

	public void printBack() {// الحلو في موضوع الدبل لينكد ليست ان اذا بدي اطبع  ريفيرس من ناحية فعالية بالكود احسن و تايم افضل بكلفني  n
		Node current = dummy;
		System.out.print("head -> dummy -> ");

		while (current.getNext() != null && current.getNext() != dummy) {
			current = current.getNext();

		}

		// System.out.println(current.getData());
		while (current != dummy) {

			System.out.print(" ->  " + current.getData());
			current = current.getPrev();

		}
		System.out.println(" null");
	}

	public void insertLast(T data) {

		Node newNode=new Node(data);
		
		if(dummy.getNext()==null) {
			newNode.setPrev(dummy);
			dummy.setNext(newNode);
		
			return; 
			
		}
		Node current=head;
		while(current.getNext()!=null) {
			current=current.getNext();
			
		}
		
		newNode.setPrev(current);
		current.setNext(newNode);
		
		
		
		

	}
	
	

}
