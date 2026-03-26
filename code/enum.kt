enum class Direction {
    NORTH, SOUTH, EAST, WEST;

    val opposite: Direction
        get() = when (this) {
            NORTH -> SOUTH
            SOUTH -> NORTH
            EAST  -> WEST
            WEST  -> EAST
        }

    fun label(): String =
        when (this) {
            NORTH -> "↑"
            SOUTH -> "↓"
            EAST -> "→"
            WEST -> "←"
        }
}

val dir = Direction.NORTH.opposite   // SOUTH
val label = Direction.EAST.label()     // "EAST: →"
