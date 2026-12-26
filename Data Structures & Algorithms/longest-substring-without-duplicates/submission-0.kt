class Solution {
    fun lengthOfLongestSubstring(s: String): Int {
    val hashSet =  HashSet<Char>()
    var left = 0
    var maxLen = 0
    for (right in s.indices) {
      while (hashSet.contains(s[right])) {
        hashSet.remove(s[left])
          left++
      }
        hashSet.add(s[right])
        val length = right - left + 1
        maxLen = maxOf(maxLen,length)
    }
    return maxLen
}
}
