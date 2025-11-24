package racingcar

class Car (
    name: Name
) {
    init {
        validate(name)
    }

    private fun validate(name: Name) {
        require(name.isShorterOrEqualTo(MAX_NAME_LENGTH)) {
            ExceptionMessage.INVALID_CAR_NAME_LENGTH.getMessage(MAX_NAME_LENGTH)
        }
    }

    companion object {
        private const val MAX_NAME_LENGTH = 5
    }
}
