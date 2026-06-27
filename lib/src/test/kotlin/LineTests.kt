import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals

class LineTests {
    @Test
    fun `test valid line length calculation`() {
        val line = Line(Point(0.0, 0.0), Point(3.0, 4.0))
        assertEquals(5.0, line.length, 0.001)
    }

    @Test
    fun `test zero length line throws exception`() {
        assertThrows<IllegalArgumentException> {
            Line(Point(1.0, 1.0), Point(1.0, 1.0))
        }
    }

    @Test
    fun `test line slope calculation`() {
        // This covers the red line 23
        val line = Line(Point(0.0, 0.0), Point(2.0, 4.0))
        assertEquals(2.0, line.slope, 0.001)
    }

    @Test
    fun `test moving a line modifies its points`() {
        // This covers the red lines 26 and 27
        val start = Point(0.0, 0.0)
        val end = Point(2.0, 2.0)
        val line = Line(start, end)

        line.move(1.5, -1.0)

        assertEquals(1.5, line.start.x, 0.001)
        assertEquals(-1.0, line.start.y, 0.001)
        assertEquals(3.5, line.end.x, 0.001)
        assertEquals(1.0, line.end.y, 0.001)
    }
}