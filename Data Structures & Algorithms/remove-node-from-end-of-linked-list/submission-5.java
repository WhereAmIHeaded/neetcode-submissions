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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head.next==null) return null;
        ListNode preFirst = new ListNode(0);
        preFirst.next = head;
        ListNode first= head;
        for(int i =0; i<n; i++){
            first= first.next;
        }
        while(first!=null){
            first = first.next;
            preFirst = preFirst.next;
        }
        if(head==preFirst.next) return head.next;
        preFirst.next = preFirst.next.next;
        return head;

    }
}
