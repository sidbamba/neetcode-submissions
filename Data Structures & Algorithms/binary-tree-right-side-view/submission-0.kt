/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun rightSideView(root: TreeNode?): List<Int> {
        val result = mutableListOf<Int>()
        val queue = ArrayDeque<TreeNode>()

        if(root == null) return result

        queue.add(root)

        while(!queue.isEmpty()) {
            val size = queue.size

            for(i in 0 until size) {
                val node = queue.removeFirst()

                if(i == size-1 ) {
                    result.add(node.`val`)
                }
                node.left?.let { queue.addLast(it) }
                node.right?.let { queue.addLast(it) }
            }
        }
        return result

    }
}
