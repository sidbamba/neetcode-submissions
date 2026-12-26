class Solution {
    fun characterReplacement(s: String, k: Int): Int {
    val count = IntArray(26)
    var left = 0
    var maxWindow = 0
    var maxCount = 0

    for (right in s.indices) {
        count[s[right] - 'A']++
        maxCount = maxOf(maxCount, count[s[right] - 'A'])
        val windowLength = right - left + 1

        if (windowLength - maxCount > k) {
            count[s[left] - 'A']--
            left++
        }

        maxWindow = maxOf(maxWindow, right - left + 1)
    }
    return maxWindow
}
}
