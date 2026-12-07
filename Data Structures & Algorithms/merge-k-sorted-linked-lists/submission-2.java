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
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode dummy = new ListNode(-1);
        ListNode cur = dummy;
       PriorityQueue<ListNode> pq = new PriorityQueue<>((a,b)->a.val-b.val);
       for(ListNode each : lists){
        if(each!=null){
            pq.offer(each);
        }
       }
       while(!pq.isEmpty()){
        ListNode temp = pq.poll();
        cur.next = temp;
        cur = cur.next;
        if(temp.next!=null){
            pq.offer(temp.next);
        }
       }
       return dummy.next;
    } 
}
