package data;

public class CursorArray<T extends Comparable<T>> {
	// هان انا بس اعلنت عن وجود اراي في سايز معين كل اندكس باشر باشر على نل لسا ما
	// عندي ولا نود
	private CursorNode<T>[] cursorArray;

	private final int max_size;

	public CursorArray(int size) {

		if (size <= 1) { // في حال انا بعتت زايس واحد او اقل منه يرفض لانه اول مطرح في الاراي محجوز للفري
							// ليست و النود يلي بعدها بحط فيها الداتا
			this.max_size = 2;
			System.out.println("  we put the capacity =2 one of it for dummy and th other to first node ");

		} else {
			this.max_size = size;
		}

		cursorArray = new CursorNode[size];

	}

	public int initialization() {
		// هان انا بدي ابلش اخلق في النود تبعوني و النيكست تبعهم بس ما بدي اوصل للخر
		// وحدة لاني بدي النيكست تبعها يرجع لعى الصفر

		for (int i = 0; i < cursorArray.length - 1; i++) {
			cursorArray[i] = new CursorNode(null, i + 1);

		}
		cursorArray[cursorArray.length - 1] = new CursorNode(null, 0);
		return 0;
	}
	
	public int malloc() {
		int p=cursorArray[0].getNext();
		cursorArray[0].setNext(cursorArray[p].getNext());
		return 0;
		
		
	}
//	public void free(int p){ 
//	    cursorArray[p] = new Node(null, cursorArray[0].getNext()); 
//	    cursorArray[0].setNext(p); 
//	}
	
	
	
	
}
