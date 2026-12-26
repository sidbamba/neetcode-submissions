class Solution {
    fun longestConsecutive(nums: IntArray): Int {
            val numSet = nums.toHashSet()
            var longest = 0
            
            for(num in nums) {
                if (num - 1 !in numSet) {
                    var length = 1
                    var current = num

                    while (current + 1 in numSet) {
                        length++
                        current++
                    }
                    longest = maxOf(longest,length)
                }
                

            }
        return longest
    }
}
