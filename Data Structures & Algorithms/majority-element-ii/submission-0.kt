class Solution {
    fun majorityElement(nums: IntArray): List<Int> {
        val limiter = nums.size / 3
        var elementMap = mutableMapOf<Int, Int>() // num, count
        var elements = mutableSetOf<Int>()
        
        nums.forEach { num ->
            elementMap[num]?.let {
                val newCount = it + 1
                if(newCount > limiter) elements.add(num)
                elementMap[num] = newCount
            } ?: run {
                if(1 > limiter) elements.add(num)
                elementMap[num] = 1
            }
        }
        return elements.toList()
    }
}
