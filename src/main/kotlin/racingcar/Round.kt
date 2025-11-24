package racingcar

data class Round(
    val value: Int
) {
    init {
        require(value > 0) { "라운드는 1 이상이어야 합니다." }
    }

    companion object {
        fun of(value: Int): Round {
            return Round(value)
        }
    }
}

