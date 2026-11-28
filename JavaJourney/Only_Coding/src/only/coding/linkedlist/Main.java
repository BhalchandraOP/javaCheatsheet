package only.coding.linkedlist;

import java.util.ArrayList;
import java.util.List;

public class Main {
	static List<List<Integer>> getSubarray(int[] arr) {
		List<List<Integer>> ans = new ArrayList<>();
		int n = arr.length;

		for (int i = 0; i <= n - 1; i++) {
			for (int j = i; j <= n - 1; j++) {
				List<Integer> subarray = new ArrayList<>();

				for (int k = i; k <= j; k++) {
					subarray.add(arr[k]);
				}

				ans.add(subarray);
			}
		}

		return ans;
	}

	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		LinkedList myLinkedList = new LinkedList(4);
//		myLinkedList.getHead();
//		myLinkedList.getTail();
//		myLinkedList.getLength();
//
//		myLinkedList.append(9); /// 1.APPEND
//
//		myLinkedList.getHead();
//		myLinkedList.getTail();
//		myLinkedList.getLength();
//
//		myLinkedList.printList(); // 2. PRINT THE LIST
//
//		myLinkedList.Prepend(2);
//		// myLinkedList.removeLast(); // 3. REMOVE LAST
//
////		myLinkedList.getHead();
////		myLinkedList.getTail();
////		myLinkedList.getLength();
//
//		myLinkedList.printList();

		int[] arr = { 1, 2, 3 };

		System.out.println(getSubarray(arr));
	}

}
