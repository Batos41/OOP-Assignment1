import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals

class RectangleTests {
    @Test
    fun `test rectangle moves all internal points simultaneously`() {
        val p1 = Point(0.0, 2.0)
        val p2 = Point(3.0, 0.0)
        val rectangle = Rectangle(p1, p2)

        // Move the whole rectangle
        rectangle.move(2.0, 2.0)

        // Verify the underlying points shifted perfectly
        assertEquals(2.0, rectangle.corner1.x, 0.0001)
        assertEquals(4.0, rectangle.corner1.y, 0.0001)
        assertEquals(5.0, rectangle.corner2.x, 0.0001)
        assertEquals(2.0, rectangle.corner2.y, 0.0001)
    }

    @Test
    fun `test zero width or height rectangle throws exception`() {
        // Zero width
        assertThrows<IllegalArgumentException> {
            Rectangle(Point(1.0, 1.0), Point(1.0, 5.0))
        }
        // Zero height
        assertThrows<IllegalArgumentException> {
            Rectangle(Point(1.0, 1.0), Point(5.0, 1.0))
        }
    }
}