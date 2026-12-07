/* Linked List Node Structure
class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
}
*/

class Solution {
  public Node mergeKLists(Node[] arr) {
    // code here

    Node result = arr[0];

    for (int i = 1; i < arr.length; i++) {
      result = mergeLists(result, arr[i]);
    }

    return result;
  }
  public Node mergeLists(Node list1, Node list2) {
    Node dummy = new Node(-1);
    Node curr = dummy;

    while (list1 != null && list2 != null) {
      if (list1.data < list2.data) {
        curr.next = list1;
        list1 = list1.next;
      } else {
        curr.next = list2;
        list2 = list2.next;
      }
      curr = curr.next;
    }

    curr.next = (list1 != null) ? list1 : list2;

    return dummy.next;
  }
}