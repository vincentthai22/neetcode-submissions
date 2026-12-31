class Solution {

    val EMPTY = 0
    val FRESH = 1
    val ROTTEN = 2

    data class GridIndex(val row: Int, val col: Int)

    fun orangesRotting(grid: Array<IntArray>): Int {
        val rottenWaveQueue = ArrayDeque<List<GridIndex>>()
        val rottenIndex = mutableListOf<GridIndex>()
        var freshCount = 0
        var minutes = 0
        for(col in grid.indices) {
            for (row in grid[col].indices) {
                when(grid[col][row]) {
                    FRESH -> freshCount++
                    ROTTEN -> rottenIndex.add(GridIndex(row, col))
                    else -> {}
                }
            }
        }

        rottenWaveQueue.add(rottenIndex)

        while(rottenWaveQueue.isNotEmpty()) {
            val newWave = mutableListOf<GridIndex>()
            // repeat(rottenWaveQueue.size) {
                val rottenIndices = rottenWaveQueue.removeFirst()

                for(gridIndex in rottenIndices) {
                    rot(grid, GridIndex(gridIndex.row+1, gridIndex.col))?.let {
                        newWave.add(it)
                        freshCount--
                    }
                    rot(grid, GridIndex(gridIndex.row-1, gridIndex.col))?.let {
                        newWave.add(it)
                        freshCount--
                    }
                    rot(grid, GridIndex(gridIndex.row, gridIndex.col+1))?.let {
                        newWave.add(it)
                        freshCount--
                    }
                    rot(grid, GridIndex(gridIndex.row, gridIndex.col-1))?.let {
                        newWave.add(it)
                        freshCount--
                    }
                }
            // }
        
            if(newWave.isNotEmpty()) {
                rottenWaveQueue.add(newWave)
                minutes++
            } 
        }
        return if(freshCount > 0) -1 else minutes
    }

    private fun rot(grid: Array<IntArray>, gridIndex: GridIndex): GridIndex? {
        if(gridIndex.col !in grid.indices) return null
        if(gridIndex.row !in grid[0].indices) return null
        val gridValue = grid[gridIndex.col][gridIndex.row]
        if(gridValue != FRESH) return null
        grid[gridIndex.col][gridIndex.row] = ROTTEN
        return gridIndex
    }
}
