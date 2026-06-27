import kotlin.math.sqrt

class Line(start: Point, end: Point) : Moveable {

    var start: Point = start
        private set

    var end: Point = end
        private set

    init {
        require(length != 0.0) { "A line cannot have a length of 0" }
    }

    val length: Double
        get() {
            val deltaX = end.x - start.x
            val deltaY = end.y - start.y
            return sqrt(deltaX * deltaX + deltaY * deltaY)
        }

    val slope: Double
        get() = (end.y - start.y) / (end.x - start.x)

    override fun move(deltaX: Double, deltaY: Double) {
        start.move(deltaX, deltaY)
        end.move(deltaX, deltaY)
    }
}