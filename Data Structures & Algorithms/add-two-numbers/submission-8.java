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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode one = l1;
        ListNode two = l2;
        ListNode dummy = new ListNode(-1);
        ListNode cur = dummy;
        int remainder = 0;
        int count = 0;
        while(l1!=null && l2!=null){
            count = l1.val + l2.val + remainder;
            remainder = 0;
            if(count>9){
                remainder = count / 10;
                count = count % 10;
            }
            cur.next = new ListNode(count);
            cur = cur.next;
            l1 = l1.next;
            l2 = l2.next;
        }
        while(l1!=null){
            count = l1.val + remainder;
            remainder = 0;
            if(count>9){
                remainder = count / 10;
                count = count % 10;
            }
            cur.next = new ListNode(count);
            cur = cur.next;
            l1 = l1.next;
        }
        while(l2!=null){
            count = l2.val + remainder;
            remainder = 0;
            if(count>9){
                remainder = count / 10;
                count = count % 10;
            }
            cur.next = new ListNode(count);
            cur = cur.next;
            l2 = l2.next;
        }
        if(remainder!=0){
            cur.next = new ListNode(remainder);
        }
        return dummy.next;
    }
}
