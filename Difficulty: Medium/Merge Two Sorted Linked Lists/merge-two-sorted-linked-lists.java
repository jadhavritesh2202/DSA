/*  Structure of Linked List Node
class Node
{
    int data;
    Node next;
    Node(int d) {
        data = d;
        next = null;
    }
} */

class Solution {
    Node sortedMerge(Node head1, Node head2) {
        // code here
        
        Node dummy = new Node(-1);
    
        
        Node curr=dummy;
        
        Node list1=head1;
        Node list2=head2;
        
        while(list1!=null && list2!=null){
            
            if(list1.data<list2.data){
                 curr.next=list1;
                 list1=list1.next;
            }else{
                curr.next=list2;
                list2=list2.next;
            }
            
            curr=curr.next;
        }
        
        //remaining
        
        if(list1!=null){
            curr.next=list1;
        }else{
            curr.next=list2;
        }
        return dummy.next;
        
        
        
        
    }
}