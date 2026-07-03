/**
 * Snake Game in Kotlin
 * Compile: kotlinc Snake.kt -include-runtime -d Snake.jar
 * Run: java -jar Snake.jar
 */

const val W = 20
const val H = 20

val snake = mutableListOf(Pair(W/2, H/2), Pair(W/2, H/2 - 1), Pair(W/2, H/2 - 2))
var dx = 0; var dy = 1
var score = 0
var food = Pair((0 until W).random(), (0 until H).random())
var gameOver = false

fun placeFood() {
    food = Pair((0 until W).random(), (0 until H).random())
}

fun clear() {
    print("\u001B[H\u001B[2J")
}

fun draw() {
    clear()
    println("\n  Score: $score")
    print("  ${"#".repeat(W + 2)}\n")
    for (y in 0 until H) {
        print("  #")
        for (x in 0 until W) {
            val p = Pair(x, y)
            when {
                snake[0] == p -> print("O")
                p in snake -> print("o")
                food == p -> print("*")
                else -> print(" ")
            }
        }
        println("#")
    }
    print("  ${"#".repeat(W + 2)}\n")
    println("  WASD to move, Q to quit")
}

fun update() {
    val head = Pair(snake[0].first + dx, snake[0].second + dy)
    if (head.first < 0 || head.first >= W || head.second < 0 || head.second >= H)
        { gameOver = true; return }
    if (head in snake) { gameOver = true; return }
    snake.add(0, head)
    if (head == food) { score++; placeFood() }
    else { snake.removeAt(snake.size - 1) }
}

fun main() {
    while (!gameOver) {
        draw()
        print("  Direction: ")
        when (readlnOrNull()) {
            "w", "W" -> if (dy != 1)  { dx = 0; dy = -1 }
            "s", "S" -> if (dy != -1) { dx = 0; dy = 1 }
            "a", "A" -> if (dx != 1)  { dx = -1; dy = 0 }
            "d", "D" -> if (dx != -1) { dx = 1; dy = 0 }
            "q", "Q" -> gameOver = true
        }
        update()
    }
    println("\n  Game Over! Final Score: $score")
}
