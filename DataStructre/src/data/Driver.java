package data;

import java.util.Random;

public class Driver {

	public static void main(String[] args) {
		LinkedList<Integer> list = new LinkedList<>();
		LinkedList<Integer> list2 = new LinkedList<>();

		QueueArray<Integer> list3 = new QueueArray<>();
//		list3.enqueue(10);
//		list3.enqueue(20);
//		list3.enqueue(40);
//		
//		list3.dequeue();
//		list3.printQueueArray();
//		Stack< Integer>stack=new Stack<Integer>();
//		stack.push(12);
//		stack.push(50);
//		stack.push(70);
//		
//		
//		stack.printStack();
//		
//		QueueStack<Integer>qStack=new QueueStack<Integer>();
//		qStack.insertQueueStack(stack, 100);
//		qStack.printQueueStack();

//		list3.addFirst(90);
//		list3.addFirst(80);
//		list3.addFirst(70);
//		list3.addFirst(50);
//		
//		list3.print();
//		System.out.println("-----------------------------");
//		list3.printreverse();
//		list3.addFirst(90);
//		list3.addFirst(87);
//		list3.addFirst(70);
//		list3.print();
//		System.out.println();
//	//	System.out.println(list3.delete(70));
//	    list3.delete(90);
//		list3.print();
//		System.out.println("--------------------------");
//
//		list3.printreverse();

//		list.addFirst(90);
//		list.addFirst(70);
//		list.addFirst(65);
//		list.addFirst(30);
//		list.addlast(50);
//		list.addFirst(20);
//		list.print();

		// System.out.println("--------------------------");

//		System.out.println(list.search(70));
//
//		System.out.println(list.search(76));

//		list.delete(50);
//		list.print();
//		System.out.println("--------------------------");
//		list.delete(50);
//		list.print();
//		System.out.println("--------------------------");
//		list.delete(20);
//		list.print();
//		System.out.println("-----------------------------");
//		list.delete(30);
//		list.print();
//		System.out.println("--------------------------");
//		list.delete(90);
//		list.print();
//		System.out.println("--------------------------");
//		list.delete(70);
//		list.print();
//		System.out.println("--------------------------");
//		
//		list.insertSorted(87);
//		list.insertSorted(30);
//		list.insertSorted(77);
//		list.insertSorted(67);
//		list.insertSorted(98);
//		list.insertSorted(107);
//		list.insertSorted(25);
//		list.print();
//		System.out.println();
//		
//		list2.insertSorted(90);
//		list2.insertSorted(87);
//		list2.insertSorted(43);
//		list2.insertSorted(97);
//		list2.insertSorted(98);
//		list2.insertSorted(17);
//		list2.insertSorted(25);
//		list2.print();
//		list.mergeLinkedListsInPlace(list2, list);
//		System.out.println();
//		list.print();
//		System.out.println();
//		list2.print();
//		
		// DDoublelinkedList<Integer> dummyDouble=new DDoublelinkedList<>();
//		
//		 dummyDouble.insertFirts(90);
//		 dummyDouble.insertFirts(70);
//		 dummyDouble.insertFirts(60);
//		 dummyDouble.insertFirts(50);
//		 
//		 dummyDouble.printFront();
//		 
//		 System.out.println();
//		 dummyDouble.printBack();
//			 
//		dummyDouble.insertLast(90);
//		
//		dummyDouble.insertLast(80);
//		dummyDouble.insertLast(70);
//		dummyDouble.insertLast(60);
//		dummyDouble.insertLast(40);
//		dummyDouble.printFront();
//		System.out.println();
//		dummyDouble.printBack();
//		
//		DCDoubleLinkedList<Integer> list3 = new DCDoubleLinkedList<>();
//
//		
//		list3.insertSorted(90);
//		list3.insertSorted(50);
//		list3.insertSorted(40);
//		list3.insertSorted(35);
//		list3.insertSorted(100);
//		list3.insertSorted(120);
//		list3.insertSorted(110);
//		list3.insertSorted(70);
//		list3.insertSorted(0);
//		
//		list3.print();
//		System.out.println();
//		list3.printreverse();

//		LinkedList<Integer> list4 = new LinkedList<>();
//		list4.insertSorted(90);
//		list4.insertSorted(80);
//		list4.insertSorted(100);
//		list4.insertSorted(60);
//		list4.insertSorted(75);
//		list4.print();
//		System.out.println();
//		list4.printBack(80);

		
		 // wrong soluation be curful 
		linkedQueue<Integer> lolo = new linkedQueue<Integer>();
		Random random = new Random(4);
		int[] array = new int[4];
		int c = 0;

		for (int i = 0; i < 60; i++) {

			if (!lolo.isEmpty()) {

				lolo.dequeue();
			}
			int r = random.nextInt(4);

			if (r == 1) {
				lolo.enqueue(1);
				c++;

			}

			if (r == 2) {
				lolo.enqueue(1);
				lolo.enqueue(1);
				c += 2;
			}
			if (r == 3) {
				lolo.enqueue(1);
				lolo.enqueue(1);
				lolo.enqueue(1);
				c += 3;

			}

		}

		if(lolo.getClass().equals(array)) {
			System.out.println(" thats what we need to show : wait ");
			
		}
		
		// Number of free time to get the number of customre

		System.out.println(" the number of the custemere : " + c);

		if (lolo.isEmpty()) {
			System.out.println(" we need to get the free time only");

		} else {
			System.out.println(" the number of the free ");
			if (lolo.getFront() != null) {
				System.out.println("Know we need to get this : " + lolo);

			}
			else {
				System.out.println(" thats whats we need to show : "+lolo);
				
				
			}
			
			
		}

	}

}
