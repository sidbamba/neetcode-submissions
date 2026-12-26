class Solution {
    fun maxProfit(prices: IntArray): Int {
    var minValue = prices[0]
    var maxProfit = 0

    for (i in 1 until prices.size) {
        if (prices[i] < minValue) {
            minValue = prices[i]
        } else {
            val profit = prices[i] - minValue
            maxProfit = maxOf(maxProfit, profit)
        }
    }
    return maxProfit
    }
}
