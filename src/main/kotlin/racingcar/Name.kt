package racingcar

import racingcar.ExceptionMessage.*

data class Name (
    val value: String
){
    init {
        validate(value)
    }

    private fun validate(value: String) {
        require(value.isNotBlank()) { INVALID_NAME_LENGTH.getMessage()}
    }
}