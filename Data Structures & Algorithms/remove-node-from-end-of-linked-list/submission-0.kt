/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun removeNthFromEnd(head: ListNode?, n: Int): ListNode? {
        var prev = head
        var curr = head

        for(i in 0 until n) {
            curr = curr?.next
        }

        if (curr == null) {
            return head?.next
        }

        while(curr?.next != null) {
            prev= prev?.next
            curr = curr?.next 
        }

        prev?.next = prev?.next?.next
        return head 
    }
}
