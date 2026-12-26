/*
// Definition for a Node.
class Node(var `val`: Int) {
    var next: Node? = null
    var random: Node? = null
}
*/

class Solution {
    fun copyRandomList(head: Node?): Node? {
        if (head == null) {
            return null
        }
        var curr = head 
        //make new node copies of each of the node 
        while (curr != null) {
            var newNode = Node(curr.`val`)
            newNode.next = curr.next
            curr.next = newNode
            curr = newNode.next
        }

        // assign the random pointer value
        curr = head
        while (curr != null) {
            curr.next?.random = curr.random?.next
            curr = curr.next?.next
        }

    // split the list 
    val newHead = head.next
    curr = head 
    var newCurr = newHead
    while (curr != null) {
        curr.next = newCurr?.next
        curr = curr.next
        if(curr != null) {
            newCurr?.next = curr.next
            newCurr = newCurr?.next
        }
    }
    return newHead
}
}
