import org.junit.jupiter.api.Assertions.assertNotSame
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class PointTests {
    @Test
    fun `test point movement updates coordinates`() {
        val point = Point(1.0, 2.0)
        point.move(3.0, -1.0)

        assertEquals(4.0, point.x, 0.0001)
        assertEquals(1.0, point.y, 0.0001)
    }

    @Test
    fun `test point cloning creates an independent copy`() {
        // Arrange: Create an initial point
        val originalPoint = Point(3.5, -2.0)

        // Act: Clone it
        val clonedPoint = originalPoint.clone()

        // Assert 1: Verify the coordinate values are identical
        assertEquals(originalPoint.x, clonedPoint.x, 0.001)
        assertEquals(originalPoint.y, clonedPoint.y, 0.001)

        // Assert 2: Verify they are distinct objects in memory (not the same reference)
        assertNotSame(originalPoint, clonedPoint)

        // Assert 3: Verify independence by moving the clone and checking the original
        clonedPoint.move(1.0, 1.0)
        assertEquals(3.5, originalPoint.x, 0.001) // Original x should still be 3.5
        assertEquals(4.5, clonedPoint.x, 0.001)   // Cloned x should now be 4.5
    }
}