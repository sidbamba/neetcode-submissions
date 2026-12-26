/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun reorderList(head: ListNode?): Unit {
        var p1 = head
        var p2 = head
        while (p2?.next?.next != null) {
            p1 = p1?.next 
            p2 = p2.next?.next
        }

        // p1 is in middle now 

        var curr = p1?.next
        p1?.next = null
        var prev: ListNode? = null 

        while(curr != null ) {
            val forward = curr.next
            curr.next = prev
            prev = curr
            curr = forward
        }

        var first = head 
        var second = prev 

        while (second != null) {
            val t1 = first?.next
            val t2 = second.next 

            first?.next = second
            second.next = t1
            first = t1
            second = t2
        }

    }
}
