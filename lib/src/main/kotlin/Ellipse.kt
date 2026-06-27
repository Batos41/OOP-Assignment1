import kotlin.math.PI

open class Ellipse(
    val center: Point,
    val radiusX: Double,
    val radiusY: Double
) : Shape(listOf(center)) {

    init {
        require(radiusX > 0.0 && radiusY > 0.0) {
            "An ellipse must have positive, non-zero radii"
        }
    }


    override val area: Double
        get() = PI * radiusX * radiusY
}