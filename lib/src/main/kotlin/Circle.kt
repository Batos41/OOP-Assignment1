class Circle(
    center: Point,
    val radius: Double
) : Ellipse(center, radius, radius) {
    init {
        // No additional validation required. Ellipse handles negative/zero radius, and the constructor
        // ensures that both are equal to each other.
    }
}