class Solution {
    fun isAnagram(s: String, t: String): Boolean {
if (s.length != t.length) return false // edge case

        val count = IntArray(26) // initialise array 

        for (i in s.indices) {
            count[s[i] - 'a']++
            count[t[i] - 'a']--
        }

        for (c in count){
            if (c != 0) return false
        }

        return true
    }
}
