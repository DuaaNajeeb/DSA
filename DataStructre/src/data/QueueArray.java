package data;

public class QueueArray<T extends Comparable<T>> {

	private int front = -1; // لفرونت يساوي سالب واحد لانه لو حطيته صفر كاني بحكي انه في عنصر مخزن جوا هاي
							// الاراي
	private int back = -1;
	private int size;
	private T[] queueArray;

	public QueueArray(int size) {
		this.size = size;
		queueArray = (T[]) new Object[size];

	}

	public boolean isFullQueue() {
		if ((back + 1) % size == front)
			return true;
		return false;

	}

	public boolean isEmpty() {
		if (front == -1 && back == -1)
			return true;
		return false;
	}

	public void enqueue(T data) {
		if (isFullQueue()) {

			return;

		} else if (isEmpty()) {// اذا كانت الكيو فاضية
			front++;
			back++;
			queueArray[back] = data;
		} else { // اضافة عادية يعني من الاصل فيها قيم
			back = (back + 1) % size;
			queueArray[back] = data;

		}

	}

	public T dequeue() {
		T data = null;

		if (isEmpty())
			System.out.println("Queue is empty");
		else if (front == back) { // اذا كان عندي بس ون ايتيم

			data = queueArray[front];
			front = back = -1;

		} else {
			// اذا عندي اكثر من ايتيم بس بزيد الفرونت واحد و مود السايز الباك ما اله دخل
			data = queueArray[front];
			front = (front + 1) % size;
		}

		return data;
	}

	public T getFront() {
		if (isEmpty()) {
			return null;

		}
		return queueArray[front];
	}

	public void clear() {
		front = -1;
		back = -1;
	}

}
