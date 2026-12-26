class Solution {
    fun findMin(nums: IntArray): Int {
    var low = 0
    var high = nums.size - 1
    var res = Int.MAX_VALUE

    while (low <= high) {
        val mid = low + (high - low) / 2
        if (nums[low] <= nums[mid]) {
            res = minOf(res,nums[low])
            low = mid + 1
        } else {
            res = minOf(res,nums[mid])
            high = mid - 1
        }
    }
    return res
}
}
