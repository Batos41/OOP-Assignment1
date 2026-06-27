import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertNotNull
import org.junit.jupiter.api.assertThrows
import kotlin.math.PI
import kotlin.test.assertEquals

class CircleTests {
    @Test
    fun `test zero or negative circle radius throws exception`() {
        assertThrows<IllegalArgumentException> {
            Circle(Point(0.0, 0.0), 0.0)
        }
        assertThrows<IllegalArgumentException> {
            Circle(Point(0.0, 0.0), -2.5)
        }
    }

    @Test
    fun `test valid circle creation and area calculation`() {
        // Arrange: Center point and a valid radius
        val center = Point(2.0, 3.0)
        val radius = 5.0

        // Act: Instantiate the circle
        val circle = Circle(center, radius)

        // Assert 1: Verify the circle was instantiated successfully
        assertNotNull(circle)

        // Assert 2: Verify the radius is tracked correctly (if exposed)
        // assertEquals(5.0, circle.radius, 0.001)

        // Assert 3: Verify the area calculation matches PI * r^2 (PI * 25 = ~78.5398)
        val expectedArea = PI * radius * radius
        assertEquals(expectedArea, circle.area, 0.001)
    }
}