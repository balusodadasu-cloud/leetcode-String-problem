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
        // 10 - 20 - 30 - 40 - 50
        ListNode prevNode = null;
        ListNode currentNode = head;
        // 20 -> 10 -> null
        while(currentNode != null)
        {   
            ListNode nextNode = currentNode.next;
            currentNode.next = prevNode;
            prevNode = currentNode;
            currentNode = nextNode;
            
        }

        return prevNode;


    }
}