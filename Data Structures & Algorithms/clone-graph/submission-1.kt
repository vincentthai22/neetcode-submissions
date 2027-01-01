/*
Definition for a Node.
class Node(var `val`: Int) {
    var neighbors: ArrayList<Node?> = ArrayList()
}
*/

class Solution {
    fun cloneGraph(node: Node?): Node? {
        if (node == null) return null

        val clones = HashMap<Node, Node>()
        clones[node] = Node(node.`val`)

        val queue = ArrayDeque<Node>()
        queue.addLast(node)

        while (queue.isNotEmpty()) {
            val curr = queue.removeFirst()
            val currClone = clones[curr]!!

            for (nbr in curr.neighbors) {
                if (nbr == null) continue
                val nbrClone = clones.getOrPut(nbr) {
                    queue.addLast(nbr)
                    Node(nbr.`val`)
                }
                currClone.neighbors.add(nbrClone)
            }
        }

        return clones[node]
    }
}
