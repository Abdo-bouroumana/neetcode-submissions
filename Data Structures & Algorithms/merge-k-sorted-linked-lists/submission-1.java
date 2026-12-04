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
        
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for(ListNode node : lists){
            ListNode curr = node;
            while(curr != null){
                minHeap.offer(curr.val);
                curr = curr.next;
            }
        }
        if(minHeap.isEmpty()) return null;

        ListNode head = new ListNode(minHeap.poll());
        ListNode curr = head;
        while(!minHeap.isEmpty()){
            ListNode node = new ListNode(minHeap.poll());
            curr.next = node;
            curr = node;
        }

        return head;
    }
}
