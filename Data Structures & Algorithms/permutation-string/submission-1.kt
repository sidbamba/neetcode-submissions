class Solution {
    fun checkInclusion(s1: String, s2: String): Boolean {
    if (s2.length < s1.length) return false    
    val lengthS1 = s1.length
    val countS1 = IntArray(26)
    val countS2 = IntArray(26)


    for (i in 0 until lengthS1) {
        countS1[s1[i] - 'a']++
        countS2[s2[i] - 'a']++
    }

    if (countS1.contentEquals(countS2)) {
        return true
    }

    for (i in lengthS1 until s2.length) {
        countS2[s2[i] - 'a']++
        countS2[s2[i - s1.length] - 'a']--
        if (countS1.contentEquals(countS2)) return true
    }
    
    return false

}
}
