package racingcar.model

import racingcar.exception.ExceptionMessage

class Car (
    val name: Name,
    var position: Position = Position(START_POSITION),
) {
    init {
        validate(name)
    }

    private fun validate(name: Name) {
        require(name.isShorterOrEqualTo(MAX_NAME_LENGTH)) {
            ExceptionMessage.INVALID_CAR_NAME_LENGTH.getMessage(MAX_NAME_LENGTH)
        }
    }

    fun move(movingRule: MovingRule) {
        if (movingRule.movable()) {
            position = position.increase()
        }
    }

    fun isAt(targetPosition: Position): Boolean {
        return position == targetPosition
    }

    companion object {
        private const val MAX_NAME_LENGTH = 5
        private const val START_POSITION = 0
    }
}
