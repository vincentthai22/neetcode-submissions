class Solution {
    fun maxArea(heights: IntArray): Int {
        var left = 0
        var right = heights.lastIndex
        var max = 0

        while(left < right) {
            val rightHeight = heights[right]
            val leftHeight = heights[left]
            val width = right - left
            val height = minOf(rightHeight, leftHeight)
            max = maxOf(width * height, max)
            
            if(rightHeight > leftHeight) {
                left++
            } else {
                right--
            }
        }
        return max
    }
}
