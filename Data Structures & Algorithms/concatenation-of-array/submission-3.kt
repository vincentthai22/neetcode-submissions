class Solution {
    fun getConcatenation(nums: IntArray): IntArray {
        return IntArray((nums.size * 2), { index ->
            if(index >= nums.size) {
                nums[index - nums.size]
            } else {
                nums[index]
            }
        })
    }
}
