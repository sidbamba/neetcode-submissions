class Solution {
    fun dailyTemperatures(temperatures: IntArray): IntArray {
    val stack = ArrayDeque<Int>()
    val res = IntArray(temperatures.size)

    for (i in temperatures.indices) {
        while (stack.isNotEmpty() && temperatures[i] > temperatures[stack.last()]) {
            val prevInd = stack.removeLast()
            res[prevInd] = i - prevInd
        }
        stack.addLast(i)
    }
    return res
}
}
