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
    public ListNode reverseList(ListNode head) {
         Stack<Integer> st=new  Stack<>();
       while(head!=null){
        st.push(head.val);
        head=head.next;
       }
       ListNode ll=new ListNode();
       ListNode d=ll;
       while(!st.isEmpty()){
        ListNode n= new ListNode(st.pop());
        d.next=n;
        d=d.next;
       }  
       return ll.next;      
    }
}