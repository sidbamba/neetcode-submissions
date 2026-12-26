/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun mergeTwoLists(list1: ListNode?, list2: ListNode?): ListNode? {
        if (list1 == null) return list2
        if (list2 == null) return list1

        return if (list1.`val` <= list2.`val`) solve(list1, list2)
               else solve(list2, list1)
    }

    private fun solve(first: ListNode, second: ListNode): ListNode {
        var curr1: ListNode = first
        var next1: ListNode? = first.next
        var curr2: ListNode? = second

        while (next1 != null && curr2 != null) {
            if (curr2.`val` >= curr1.`val` && curr2.`val` <= next1.`val`) {
                val next2 = curr2.next
                curr1.next = curr2
                curr2.next = next1
                curr1 = curr2
                curr2 = next2
            } else {
                curr1 = next1
                next1 = next1.next
            }
        }

        if (next1 == null) curr1.next = curr2

        return first
    }
}