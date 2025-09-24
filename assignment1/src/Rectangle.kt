class Rectangle(val height: Int, val width: Int) {
    fun isSquare(): Boolean {
        return height == width
    }
}
fun main() {
    val rectangle = Rectangle(10, 20)
    println(rectangle.isSquare())
    val square = Rectangle(15, 15)
    println(square.isSquare())
}