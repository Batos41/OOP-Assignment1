class Point(x: Double, y: Double) : Moveable {
    var x: Double = x
        private set

    var y: Double = y
        private set

    override fun move(deltaX: Double, deltaY: Double) {
        x += deltaX
        y += deltaY
    }

    fun clone(): Point {
        return Point(x, y)
    }
}
