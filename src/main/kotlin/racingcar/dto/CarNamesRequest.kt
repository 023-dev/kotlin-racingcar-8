package racingcar.dto

import racingcar.exception.ExceptionMessage

data class CarNamesRequest(
    val carNames: List<String>
) {
    companion object {
        private const val DELIMITER = ","

        fun of(input: String): CarNamesRequest {
            require(input.isNotBlank()) {
                ExceptionMessage.EMPTY_INPUT.getMessage()
            }

            val names = input.split(DELIMITER)
                .map { it.trim() }

            return CarNamesRequest(names)
        }
    }
}

