class Solution {
    fun largestRectangleArea(heights: IntArray): Int {
        val n = heights.size
        val nearestSmallestLeft = IntArray(n) { -1 }
        val nearestSmallestRight = IntArray(n) { -1 }
        var maxArea = 0
        val stack = ArrayDeque<Int>()

        for (i in 0 until n) {
            while (stack.isNotEmpty() && heights[stack.last()] >= heights[i]) {
                stack.removeLast()
            }
            nearestSmallestLeft[i] = if (stack.isEmpty()) -1 else stack.last()
            stack.addLast(i)
        }

        stack.clear()

        for (i in n - 1 downTo 0) {
            while (stack.isNotEmpty() && heights[stack.last()] >= heights[i]) {
                stack.removeLast()
            }
            nearestSmallestRight[i] = if (stack.isEmpty()) n else stack.last()
            stack.addLast(i)
        }

        for (i in 0 until n) {
            maxArea = maxOf(maxArea, heights[i] * (nearestSmallestRight[i] - nearestSmallestLeft[i] - 1))
        }
        return maxArea
    }
}