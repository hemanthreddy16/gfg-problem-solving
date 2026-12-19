/* Structure of linked list Node
class Node {
    int data;
    Node next;
    Node(int key) {
        data = key;
        next = null;
    }
}*/

class Solution {
    public Node inPlace(Node root) {
        // code Here
        if(root==null || root.next==null){
            return root;
        }
        Node slow=root;
        Node fast=root.next;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        Node second=slow.next;
        slow.next=null;
        
        Node curr=second;
        Node prev=null;
        while(curr!=null){
            Node next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
            
        }
        return merge(root,prev);
    }
    private Node merge(Node l1,Node l2){
        Node head=l1;
        while(l2!=null){
            Node temp1=l1.next;
            Node temp2=l2.next;
            l1.next=l2;
            l2.next=temp1;
            l1=temp1;
            l2=temp2;
        }
        return head;
    }
}