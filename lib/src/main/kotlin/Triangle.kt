import kotlin.math.abs

class Triangle(
    val corner1: Point,
    val corner2: Point,
    val corner3: Point
) : Shape(listOf(corner1, corner2, corner3)) {

    init {
        require(area > 0.0) {
            "A triangle cannot have an area of 0 (the three points cannot be collinear)"
        }
    }

    // Overriding the abstract area property using the Shoelace formula
    override val area: Double
        get() = 0.5 * abs(
            corner1.x * (corner2.y - corner3.y) +
            corner2.x * (corner3.y - corner1.y) +
            corner3.x * (corner1.y - corner2.y)
        )
}