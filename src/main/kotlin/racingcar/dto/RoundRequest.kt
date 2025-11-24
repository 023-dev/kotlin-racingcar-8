package racingcar.dto

import racingcar.exception.ExceptionMessage

data class RoundRequest(
    val round: Int
) {
    companion object {
        fun of(input: String): RoundRequest {
            require(input.isNotBlank()) {
                ExceptionMessage.EMPTY_INPUT.getMessage()
            }

            return try {
                val round = input.toInt()
                RoundRequest(round)
            } catch (e: NumberFormatException) {
                throw IllegalArgumentException(ExceptionMessage.INVALID_NUMBER.getMessage())
            }
        }
    }
}

