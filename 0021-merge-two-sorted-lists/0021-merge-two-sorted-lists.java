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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if(list1 == null){
            return list2;
        }
        if(list2 == null){
            return list1;
        }

        ListNode first = list1;
        ListNode second = list2;
        ListNode dummy = new ListNode(0);
        ListNode head = dummy;

        while(first != null && second != null){
            if(first.val <= second.val){
                head.next = first;
                first = first.next;
            }else{
                head.next = second;
                second = second.next;
            }
            head = head.next;
        }

        if(first != null){
            head.next = first;
        }

        if(second != null){
            head.next = second;
        }

        return dummy.next;
    }
}