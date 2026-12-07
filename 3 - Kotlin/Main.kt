import java.io.File

fun main() {
    var lines = getInput()
    var grid = getBooleanGrid(lines)
    println(getNumberOfRotatedSquares(grid))
    //var testCases = getSquareTestCases()
    // var testCases = getRotatedTestCases()
    // runTestCases(testCases)
}
fun runTestCases( testCases: Map<List<String>, Int>)
{
    for ((gridLines, expectedScore) in testCases) {
        var grid = getBooleanGrid(gridLines)
        var numberOfSquares = getNumberOfRotatedSquares(grid)
        println("$numberOfSquares vs $expectedScore")
    }
}
fun printFullGrid(grid : Array<BooleanArray>)
{
    var stringThing = buildString {
        for (i in grid.indices) 
        {
            for (j in grid[i].indices)
            {
                append(grid[i][j])
            }
            appendLine()
        }
    }
    println(stringThing);
}

fun getNumberOfSquares(grid : Array<BooleanArray>) : Int {
    var numberOfSquares = 0
    for (i in 0 until grid.lastIndex) {
        for (j in 0 until grid[i].lastIndex) {
            if (grid[i][j]) {
                // println("($j,$i)")
                for (k in j+1 ..grid[i].lastIndex) {
                    if (grid[i][k])
                    {
                        // println("($j,$i)")
                        var diff = k-j
                        if (diff + i <= grid.lastIndex && grid[i+diff][j] && grid[i+diff][k]) {
                            // println("$i $j $k $diff")
                            numberOfSquares++
                        }
                    }
                }
            }
        }
    }
    return numberOfSquares
}
fun getNumberOfRotatedSquares(grid : Array<BooleanArray>) : Int {
    var numberOfSquares = 0
    for (i in 0 until grid.lastIndex) {
        for (j in 0 until grid[i].lastIndex) {
            if (grid[i][j]) {
                // println("($j,$i)")
                for (u in i ..grid.lastIndex) {
                    for (k in j+1 ..grid[u].lastIndex) {
                        if (grid[u][k])
                        {
                            //i = 0, j = 0, u = 0(i), k = 4. DiffColumn = 4
                            var diffColumn = k-j
                            var diffRow = u-i
                            if (diffColumn + i <= grid.lastIndex && diffColumn + u <= grid.lastIndex
                                && j - diffRow >= 0 && k - diffRow >= 0
                                && grid[i+diffColumn][j- diffRow] && grid[u+diffColumn][k-diffRow]) {
                                // println("$i $j $k $diff")
                                numberOfSquares++
                            }
                        }
                    }
                    if (u -i > j)
                        break
                }
            }
        }
    }
    return numberOfSquares
}

fun getInput() :   List<String> {
    val lines = File("input.txt").readLines()
    return lines
}
fun getBooleanGrid(lines :  List<String>) : Array<BooleanArray>{
    val grid = Array(lines.size) { BooleanArray(lines[0].length) }
    for (i in lines.indices) 
    {
        for (j in lines[i].indices)
        {
            grid[i][j] = lines[i][j] == '#'
        }
    }
    return grid
}
fun getSquareTestCases() : Map<List<String>, Int> {
    //Contains 1
    val square1 = """
        #...#
        .....
        .....
        .....
        #...#
    """.trimIndent().lines()

    val square2 = """
        .#..#
        .....
        .....
        .#..#
        .....
    """.trimIndent().lines()

    val square3 = """
        .....
        .....
        .##..
        .##..
        .....
    """.trimIndent().lines()
    //Contains 2
    val square4 = """
        #..#
        .##.
        .##.
        #..#
    """.trimIndent().lines()

    val square5 = """
        #...#
        .....
        ..#.#
        .....
        #.#.#
    """.trimIndent().lines()

    val square6 = """
        #...#..
        .......
        ..#...#
        .......
        #...#..
        .......
        ..#...#
    """.trimIndent().lines()

    val square7 = """
        .##..
        .##.#
        .....
        #.##.
        ..##.
    """.trimIndent().lines()

    //Contains 5
    val square8 = """
        #.#.#
        .....
        #.#.#
        .....
        #.#.#
    """.trimIndent().lines()

    val square9 = """
        #####
        #####
        #####
        #####
        #####
    """.trimIndent().lines()

    val square10 = """
        #.###
        .##.#
        ##.##
        .#.#.
        .##.#
    """.trimIndent().lines()

    return mapOf(
        square1 to 1,
        square2 to 1,
        square3 to 1,
        square4 to 2,
        square5 to 2,
        square6 to 2,
        square7 to 2,
        square8 to 5,
        square9 to 30,
        square10 to 1
    )
}
fun getRotatedTestCases() : Map<List<String>, Int> {
    //Contains 1
    val square1 = """
        #...#
        .....
        .....
        .....
        #...#
    """.trimIndent().lines()

    val square2 = """
        .#...
        ....#
        .....
        #....
        ...#.
    """.trimIndent().lines()

    val square3 = """
        ..#..
        .....
        #...#
        .....
        ..#..
    """.trimIndent().lines()
   
    val square4 = """
        ....#..
        .......
        #......
        .......
        ......#
        .......
        ..#....
    """.trimIndent().lines()
//contains 6
    val square5 = """
        #..#..#
        .......
        .......
        #..#..#
        .......
        .......
        #..#..#
    """.trimIndent().lines()

    val square6 = """
        ..#....
        ....#..
        .#....#
        ...#...
        #....#.
        ..#....
        ....#..
    """.trimIndent().lines()

    val square7 = """
        #.###
        .##.#
        ##.##
        .#.#.
        .##.#
    """.trimIndent().lines()

    val square8 = """
        #######
        #######
        #######
        #######
        #######
        #######
        #######
    """.trimIndent().lines()

    return mapOf(
        square1 to 1,
        square2 to 1,
        square3 to 1,
        square4 to 1,
        square5 to 6,
        square6 to 6,
        square7 to 5,
        square8 to 196
    )
}
