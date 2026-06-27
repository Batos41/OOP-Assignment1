import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertNotNull
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals

class TriangleTests {
    @Test
    fun `test valid triangle creation and area calculation`() {
        // Arrange: Create 3 points that form a right-angled triangle
        // Base = 3.0, Height = 4.0
        val p1 = Point(0.0, 0.0)
        val p2 = Point(3.0, 0.0)
        val p3 = Point(0.0, 4.0)

        // Act: Instantiate the triangle
        val triangle = Triangle(p1, p2, p3)

        // Assert: Verify it exists and the Shoelace formula yields exactly 6.0
        assertNotNull(triangle)

        // Expected area: 0.5 * base * height = 0.5 * 3 * 4 = 6.0
        assertEquals(6.0, triangle.area, 0.001)
    }

    @Test
    fun `test collinear points throw exception due to zero area`() {
        // Completely identical points guarantee an area of exactly 0.0
        val p1 = Point(0.0, 0.0)
        val p2 = Point(0.0, 0.0)
        val p3 = Point(0.0, 0.0)

        assertThrows<IllegalArgumentException> {
            Triangle(p1, p2, p3)
        }
    }

    @Test
    fun `test collinear points triangle throws exception`() {
        // Points on a straight line do not make a triangle
        assertThrows<IllegalArgumentException> {
            Triangle(Point(0.0, 0.0), Point(1.0, 1.0), Point(2.0, 2.0))
        }
    }
}