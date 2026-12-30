/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
     var best = 0 

    fun diameterOfBinaryTree(root: TreeNode?): Int {
        diameter(root)
        return best
    }

    fun diameter(root: TreeNode?): Int {
        if (root == null) return 0

        val left = diameter(root.left)
        val right = diameter(root.right)

        best = maxOf(best, left+right)

        return 1 + maxOf(left,right)
    }
}
