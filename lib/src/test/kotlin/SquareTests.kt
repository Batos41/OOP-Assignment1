import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals

class SquareTests {
    @Test
    fun `test invalid square dimensions throw exception`() {
        assertThrows<IllegalArgumentException> {
            Square(Point(0.0, 0.0), Point(4.0, 2.0))
        }
    }

    @Test
    fun `test square floating point precision validation passes`() {
        // Construct points that might cause minor floating point noise
        val p1 = Point(0.0, 1.000000000000001)
        val p2 = Point(1.0, 0.0)

        // This should pass cleanly thanks to our epsilon/delta logic!
        val square = Square(p1, p2)
        assertEquals(1.0, square.area, 0.0001)
    }
}