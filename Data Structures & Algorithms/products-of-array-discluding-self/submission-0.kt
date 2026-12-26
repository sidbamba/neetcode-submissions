class Solution {
    fun productExceptSelf(nums: IntArray): IntArray {
        val n = nums.size
        val output = IntArray(n)
        output[0] = 1

        for(i in 1 until n) {
            output[i] = output[i - 1] * nums[i - 1]
        }

        var suffix = 1

        for (i in n-1 downTo 0) {
            output[i] = output[i] * suffix
            suffix *= nums[i]
        }

        return output

    }
}
