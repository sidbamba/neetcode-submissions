/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun isValidBST(root: TreeNode?): Boolean {
        return check(root, Long.MIN_VALUE, Long.MAX_VALUE)
    }

    fun check(node: TreeNode?,min: Long, max: Long): Boolean {
        if (node == null) return true

        val value = node.`val`.toLong()

        if (value <= min || value >= max) return false 

        return check(node.left, min, value) && check(node.right, value, max)
    }
}
