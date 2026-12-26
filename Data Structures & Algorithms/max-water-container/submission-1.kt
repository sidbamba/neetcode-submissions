class Solution {
    fun maxArea(heights: IntArray): Int {
    var result = 0
    var left = 0
    var right = heights.size - 1
    while (left < right) {
        val width = right - left
        val height = minOf(heights[left], heights[right])
       result = maxOf(result, width * height)
        if (heights[left] < heights[right]) {
            left++
        } else
            right--
    }
    return result
}
}
