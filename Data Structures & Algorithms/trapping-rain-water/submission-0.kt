class Solution {
    fun trap(height: IntArray): Int {
        if (height.isEmpty()) return 0
        var left = 0
        var right = height.lastIndex
        var leftMax = height[left]
        var rightMax = height[right]
        var total = 0

        while (left < right) {
            if (leftMax <= rightMax) {
                left++
                leftMax = maxOf(leftMax, height[left])
                total += leftMax - height[left]
            } else {
                right--
                rightMax = maxOf(rightMax, height[right])
                total += rightMax - height[right]
            }
        }
        return total
    }
}
