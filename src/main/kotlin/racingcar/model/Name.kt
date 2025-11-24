package racingcar.model

import racingcar.exception.ExceptionMessage.*

data class Name (
    val value: String
){
    init {
        validate(value)
    }

    private fun validate(value: String) {
        require(value.isNotBlank()) { INVALID_NAME_LENGTH.getMessage()}
    }

    fun length() = value.length

    fun isShorterOrEqualTo(maxLength: Int) = this.length() <= maxLength
}