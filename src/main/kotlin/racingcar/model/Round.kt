package racingcar.model

import racingcar.exception.ExceptionMessage

@ConsistentCopyVisibility
data class Round private constructor (
    val value: Int
) {
    fun hasNextRound(): Boolean {
        return value > 0
    }

    fun decrease(): Round {
        return Round(value - 1)
    }

    companion object {
        private const val MIN_ROUND = 1
        private const val MAX_ROUND = 100

        fun of(value: Int): Round {
            validate(value)
            return Round(value)
        }

        private fun validate(value: Int) {
            require(value >= MIN_ROUND) {
                ExceptionMessage.INVALID_ROUND_MIN.getMessage(MIN_ROUND)
            }
            require(value <= MAX_ROUND) {
                ExceptionMessage.INVALID_ROUND_MAX.getMessage(MAX_ROUND)
            }
        }
    }
}