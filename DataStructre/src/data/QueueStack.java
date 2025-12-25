package data;

public class QueueStack<T extends Comparable<T>> {
	Stack temp = new Stack<>();
	private Node front;
	private Node back;

	public void insertQueueStack(Stack stack, T data) {

		while (!stack.isEmpty()) {

			temp.push(stack.pop());

		}

		stack.push(data);

		while (!temp.isEmpty()) {

			stack.push(temp.pop());

		}

	}

	public void printQueueStack() {
		while (!temp.isEmpty()) {
			System.out.println(temp.peek().getData());
			temp.pop();

		}
	}

}
