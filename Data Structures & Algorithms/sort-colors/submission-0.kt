class Solution {
    val RED = 0
    val WHITE = 1
    val BLUE = 2
    fun sortColors(nums: IntArray) {
        val colorMap = mutableMapOf<Int, MutableList<Int>>()

        nums.forEach {
            val map = colorMap.getOrPut(it, {mutableListOf()})
            map.add(it)
        }

        var index = 0
        for(i in RED .. BLUE) {
            colorMap[i]?.forEach {
                nums[index++] = it
            }
        }
    }
}
