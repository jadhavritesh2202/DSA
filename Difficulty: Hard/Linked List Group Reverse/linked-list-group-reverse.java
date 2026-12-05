
class Solution {
    public Node reverseKGroup(Node head, int k) {

        if (head == null || k <= 1) {
            return head;
        }

        Node prevHead = null;
        Node currHead = head;
        Node ansNode = null;

        while (currHead != null) {

            Node prev = null;
            Node curr = currHead;
            Node next = null;

            // Reverse current group
            for (int j = 0; j < k && curr != null; j++) {
                next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }

            // Connect reversed group
            if (prevHead == null) {
                ansNode = prev;
            } else {
                prevHead.next = prev;
            }

            // Original group head becomes tail
            prevHead = currHead;
            currHead = curr;
        }

        return ansNode;
    }
}
