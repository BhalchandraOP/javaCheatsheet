package onlyCoding.Stack;

public class StackMain {

	public static void main(String[] args) {
		Stack myStack = new Stack(7);
//		myStack.getHeight();
//		myStack.getTop();
		myStack.push(23);
		myStack.push(3);
		myStack.push(11);

		myStack.printStack();
		myStack.getTop();

		System.out.println("----------");
		myStack.pop();
		System.out.println("----------");
		myStack.printStack();
		myStack.getTop();

	}
}
