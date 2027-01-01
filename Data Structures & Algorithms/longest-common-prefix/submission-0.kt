class Solution {
    fun longestCommonPrefix(strs: Array<String>): String {
        var shortest = Int.MAX_VALUE
        var prefix = StringBuilder()
        strs.forEach { shortest = minOf(shortest, it.length) }
        
        if(shortest == Int.MAX_VALUE) return ""
        
        for(i in 0 until shortest) {
            var matches: Boolean
            var curr = strs.first()[i]
            strs.forEach { 
                it[i]
                matches = it[i] == curr
                if(!matches) return prefix.toString()
            }
            prefix.append(curr)
        }
        return prefix.toString()
    }
}
