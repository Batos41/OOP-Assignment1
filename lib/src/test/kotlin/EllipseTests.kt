import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.math.PI
import kotlin.test.assertEquals

class EllipseTests {
    @Test
    fun `test zero or negative ellipse radii throws exception`() {
        // Invalid X radius
        assertThrows<IllegalArgumentException> {
            Ellipse(Point(0.0, 0.0), 0.0, 3.0)
        }
        // Invalid Y radius
        assertThrows<IllegalArgumentException> {
            Ellipse(Point(0.0, 0.0), 4.0, -1.0)
        }
    }

    @Test
    fun `test ellipse area calculation`() {
        // Arrange: Create an ellipse with center (0,0), radiusX = 4.0, radiusY = 5.0
        val ellipse = Ellipse(Point(0.0, 0.0), 4.0, 5.0)

        // Act: Retrieve the calculated area
        val actualArea = ellipse.area

        // Assert: Expected area is PI * 4.0 * 5.0 = 20 * PI (~62.8318)
        val expectedArea = PI * 4.0 * 5.0
        assertEquals(expectedArea, actualArea, 0.001)
    }
}