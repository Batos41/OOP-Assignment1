abstract class Shape(private val points: List<Point>) : Moveable {

    abstract val area: Double

    override fun move(deltaX: Double, deltaY: Double) {
        points.forEach { it.move(deltaX, deltaY) }
    }
}