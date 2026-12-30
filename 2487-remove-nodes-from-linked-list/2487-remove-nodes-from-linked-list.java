/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode removeNodes(ListNode head) {
        ListNode dummy=new ListNode(0);
        Stack<Integer> s=new Stack<>();
        s.push(head.val);
        ListNode t=head.next;


        while(t!=null){
            while(!s.isEmpty()&&s.peek()<t.val){
                s.pop();
            }
            s.push(t.val);
            t=t.next;
        }
        ListNode temp = dummy;

        Stack<Integer> s2 = new Stack<>();

        while (!s.isEmpty()) {
            s2.push(s.pop());
        }

        while (!s2.isEmpty()) {
            temp.next = new ListNode(s2.pop());
            temp = temp.next;
        }


        return dummy.next;
    }
}