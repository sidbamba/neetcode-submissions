class Solution {
    fun minEatingSpeed(piles: IntArray, h: Int): Int {
    var left = 1
    var right = piles.max()
    var result = right

    while (left <= right) {
        val mid = left + (right - left) / 2

        if (isFeaseable(piles, mid) <= h) {
            result = mid
            right = mid - 1
        } else
            left = mid + 1
    }
    return result
}

fun isFeaseable(piles: IntArray, mid : Int): Long {
    var hours = 0L
    for (pile in piles) {
        hours += (pile + mid - 1)/ mid
    }
    return hours
}
}
