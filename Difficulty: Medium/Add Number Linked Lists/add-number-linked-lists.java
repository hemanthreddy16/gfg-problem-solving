/*
class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}
*/

class Solution {
    public Node addTwoLists(Node head1, Node head2) {

        head1 = reverse(head1);
        head2 = reverse(head2);

        Node dummy = new Node(0);
        Node temp = dummy;

        int c = 0;

        while (head1 != null || head2 != null || c != 0) {
            int sum = 0;

            if (head1 != null) {
                sum += head1.data;
                head1 = head1.next;
            }

            if (head2 != null) {
                sum += head2.data;
                head2 = head2.next;
            }

            sum += c;
            c = sum / 10;

            Node a = new Node(sum % 10);
            temp.next = a;
            temp = temp.next;
        }

        Node ans = reverse(dummy.next);

        
        while (ans != null && ans.data == 0 && ans.next != null) {
            ans = ans.next;
        }

        return ans;
    }

    public Node reverse(Node head) {
        Node prev = null;
        Node curr = head;

        while (curr != null) {
            Node nextt = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextt;
        }

        return prev;
    }
}