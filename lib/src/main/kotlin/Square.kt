import kotlin.math.abs

class Square(
    corner1: Point, 
    corner2: Point
) : Rectangle(corner1, corner2) {
    init {
        // Define a small tolerance for floating-point precision errors
        val epsilon = 0.000001
        require(abs(width - height) < epsilon) {
            "A square must have equal width and height (Width: $width, Height: $height)"
        }
    }
}