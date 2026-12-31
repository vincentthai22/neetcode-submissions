class Solution {
    fun isPalindrome(s: String): Boolean {
        val s = s.replace(Regex("[^a-zA-Z0-9]"), "").lowercase()
        var left = 0
        var right = s.lastIndex

        println("s: $s")

        while(left < right) {
            if(s[left++] != s[right--]) {
                return false
            }
        }
        return true
    }
}
