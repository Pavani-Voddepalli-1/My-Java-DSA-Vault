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
    public ListNode deleteDuplicates(ListNode head) {
      Set<Integer> s=new HashSet<>();
      while(head!=null){
        s.add(head.val);
        head=head.next;
      }
      List<Integer> list = new ArrayList<>(s);
      Collections.sort(list);
      ListNode ll=new ListNode();
      ListNode d=ll;
      int i=0;
      while(i<list.size()){
        ListNode n = new ListNode(list.get(i));
        d.next=n;
        d=d.next;
        i++;
      }
      return ll.next;
    }
}