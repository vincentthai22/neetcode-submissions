class Solution {
    fun ladderLength(beginWord: String, endWord: String, wordList: MutableList<String>): Int {
        var stepCount = 1

        val wordSet = wordList.toMutableSet()
        val bfsQueue = ArrayDeque<String>()
        val aToZ = 'a' .. 'z'

        if(wordSet.contains(endWord).not()) return 0

        bfsQueue.add(beginWord)
        wordSet.remove(beginWord)

        while(bfsQueue.isNotEmpty()) {

            repeat(bfsQueue.size) {
                val currWord = bfsQueue.removeFirst()
                val currArray = currWord.toCharArray()

                currArray.forEachIndexed { index, ch ->
                    val restore = currArray[index]
                    for(char in aToZ) {
                        currArray[index] = char
                        val newWord = String(chars = currArray)
                        if(wordSet.contains(newWord)) {
                            println("$currWord -> $newWord stepCount: $stepCount")
                            if(newWord == endWord) return stepCount + 1
                            bfsQueue.addLast(newWord)
                            wordSet.remove(newWord)
                        }
                    }
                    currArray[index] = restore
                }
            }
            stepCount++
        }
        return 0
    }
}
