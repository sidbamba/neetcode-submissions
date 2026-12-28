/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    val indexOf = HashMap<Int,Int>()
    var preIdx = 0

    fun buildTree(preorder: IntArray, inorder: IntArray): TreeNode? {
        inorder.forEachIndexed {i,v -> indexOf[v] = i }
        return build(preorder = preorder, left = 0, inorder.lastIndex)

    }

    fun build(preorder: IntArray, left: Int, right: Int): TreeNode?{
        if(left > right) return null
        val root = TreeNode(preorder[preIdx++])
        val mid = indexOf[root.`val`]!!

        root.left = build(preorder, left, mid-1)
        root.right = build(preorder, mid+1, right)
        return root
    }
}
