/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    var isBalanced = true

    fun isBalanced(root: TreeNode?): Boolean {
        depth(root)
        return isBalanced
    }

    fun depth(root: TreeNode?): Int {
        if(root == null) return 0

        val left = depth(root.left)
        val right = depth(root.right)

        if (abs(left - right) > 1) {
            isBalanced = false
        }

        return 1+ maxOf(right,left)
    }
}
