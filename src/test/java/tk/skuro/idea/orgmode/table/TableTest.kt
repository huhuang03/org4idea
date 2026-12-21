package tk.skuro.idea.orgmode.table

import org.junit.Assert
import org.junit.Test

/**
 * @author huhuang03
 */
class TableTest {
    @Test
    fun testParseLine() {
        var rst = parseLine("|")
        Assert.assertEquals(1, rst.size)
        Assert.assertEquals(ParseLineCell("", -1), rst[0])

        rst = parseLine("||")
        Assert.assertEquals(1, rst.size)
        Assert.assertEquals(ParseLineCell("", 1), rst[0])
    }

    @Test
    fun testCalcOffsetIsRelativeToTableStart() {
        val table = Table(
            listOf(
                Cell(0, 0, 1, "a"),
                Cell(0, 1, 5, "b"),
                Cell(1, 0, 9, "c"),
                Cell(1, 1, 13, "d"),
            ),
            false
        )

        val nextPos = table.doTabAtOffset(1)

        Assert.assertEquals(Pos(0, 1), nextPos)
        Assert.assertEquals(6, table.calcOffset(nextPos))
    }

    @Test
    fun testTabInLastCellCreatesNewLineAndMovesToFirstCell() {
        val table = Table(
            listOf(
                Cell(0, 0, 1, "a"),
                Cell(0, 1, 5, "b"),
            ),
            false
        )

        val nextPos = table.doTabAtOffset(5)

        Assert.assertEquals(Pos(1, 0), nextPos)
        Assert.assertEquals("| a | b |\n|   |   |", table.calcText())
        Assert.assertEquals(12, table.calcOffset(nextPos))
    }

    @Test
    fun testCalcTextKeepsTrailingNewLine() {
        val table = Table(
            listOf(
                Cell(0, 0, 1, "a"),
                Cell(0, 1, 5, "b"),
            ),
            false,
            true
        )

        val nextPos = table.doTabAtOffset(5)

        Assert.assertEquals(Pos(1, 0), nextPos)
        Assert.assertEquals("| a | b |\n|   |   |\n", table.calcText())
        Assert.assertEquals(12, table.calcOffset(nextPos))
    }
}
