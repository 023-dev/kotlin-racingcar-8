package racingcar.model

data class Position (
    val value: Int
) : Comparable<Position> {
    fun increase(): Position {
        return Position(value + 1)
    }

    override fun compareTo(other: Position): Int {
        return value.compareTo(other.value)
    }
}