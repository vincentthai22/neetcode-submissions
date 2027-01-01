class Solution {
    fun twoSum(numbers: IntArray, target: Int): IntArray {
        var left = 0
        var right = numbers.lastIndex

        while(left < right) {
            val leftNum = numbers[left]
            val rightNum = numbers[right]
            val total = leftNum + rightNum
            if(total == target) {
                return intArrayOf(left+1, right+1)
            } else if (total > target) {
                right--
            } else {
                left++
            }
        }
        return intArrayOf(left+1, right+1)
    }
}
