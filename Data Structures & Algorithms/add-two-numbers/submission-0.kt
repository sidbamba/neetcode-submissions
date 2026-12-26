/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun addTwoNumbers(l1: ListNode?, l2: ListNode?): ListNode? {
        var list1 = l1
        var list2 = l2
        var carry = 0
        var ansHead = ListNode(-1)
        var ansTail = ansHead

        while (list1 != null || list2 != null || carry != 0) {
            var sum = 0
            if (list1 != null) {
                sum = sum + list1.`val`
                list1 = list1.next
            }
            if (list2 != null) {
                sum = sum + list2.`val`
                list2 = list2.next
            }
            sum = sum + carry
            val digit = sum%10
            carry = sum/10
            
            val newNode = ListNode(digit)
            ansTail.next = newNode
            ansTail = newNode
        }
    
    // head ko theek krna
        return ansHead.next
    }   
}
