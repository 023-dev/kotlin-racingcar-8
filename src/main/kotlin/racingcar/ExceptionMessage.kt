package racingcar

enum class ExceptionMessage(private val message: String) {
    INVALID_NAME_LENGTH("이름은 1자 이상이어야 한다."),
    INVALID_CAR_NAME_LENGTH("자동차 이름은 %d자 이하여야 합니다."),
    ;

    fun getMessage(): String = message
    fun getMessage(vararg args: Any): String = message.format(*args)
}