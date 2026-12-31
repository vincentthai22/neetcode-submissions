class Solution {
    val WATER =  -1
    val TREASURE = 0
    val INF = Int.MAX_VALUE

    data class GridIndex(val row: Int, val col: Int)

    fun islandsAndTreasure(grid: Array<IntArray>) {

        val distanceIndices = ArrayDeque<GridIndex>()

        grid.forEachIndexed { col, ints ->
            ints.forEachIndexed { row, i ->
                if(i == TREASURE) {
                    distanceIndices.add(GridIndex(row = row, col = col))
                }
            }
        }

        // find all treasure
        // bfs from each treasure point
        // cannot replace distance if replacer is larger

        while(distanceIndices.isNotEmpty()) {
            repeat(distanceIndices.size) {
                val currDistanceIndex = distanceIndices.removeFirst()
                val newValue = grid[currDistanceIndex.col][currDistanceIndex.row] + 1

                recordDistance(grid, GridIndex(currDistanceIndex.row + 1, currDistanceIndex.col), newValue)?.let {
                    distanceIndices.addLast(it)
                }
                recordDistance(grid, GridIndex(currDistanceIndex.row - 1, currDistanceIndex.col), newValue)?.let {
                    distanceIndices.addLast(it)
                }
                recordDistance(grid, GridIndex(currDistanceIndex.row, currDistanceIndex.col + 1), newValue)?.let {
                    distanceIndices.addLast(it)
                }
                recordDistance(grid, GridIndex(currDistanceIndex.row, currDistanceIndex.col - 1), newValue)?.let {
                    distanceIndices.addLast(it)
                }
            }
        }
    }

    private fun recordDistance(grid: Array<IntArray>, gridIndex: GridIndex, newValue: Int): GridIndex? {
        if (gridIndex.col !in grid.indices) return null
        if (gridIndex.row !in grid[0].indices) return null
        val gridValue = grid[gridIndex.col][gridIndex.row]
        if (gridValue == WATER) return null
        if(newValue >= gridValue) return null
        grid[gridIndex.col][gridIndex.row] = newValue
        return gridIndex
    }
}
