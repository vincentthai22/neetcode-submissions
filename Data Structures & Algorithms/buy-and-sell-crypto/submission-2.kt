class Solution {
     fun maxProfit(prices: IntArray): Int {
        var lowest = prices.first()
        var max = 0
        prices.forEachIndexed { index, i -> 
            if(index == 0) return@forEachIndexed
            if(i < lowest) {
                lowest = i
            } else {
                max = maxOf(i - lowest, max)
            }
        }
        return max
    }
}
