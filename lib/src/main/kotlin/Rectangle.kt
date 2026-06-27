import kotlin.math.abs

open class Rectangle(
    val corner1: Point, 
    val corner2: Point
) : Shape(listOf(corner1, corner2)) {

    init {
        require(width != 0.0 && height != 0.0) { 
            "A rectangle cannot have a width or height of 0" 
        }
    }

    val width: Double
        get() = abs(corner2.x - corner1.x)

    val height: Double
        get() = abs(corner2.y - corner1.y)

    override val area: Double
        get() = width * height
}