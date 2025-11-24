package racingcar

enum class ExceptionMessage(private val message: String) {
    INVALID_NAME_LENGTH("이름은 1자 이상이어야 한다.");

    public fun getMessage(): String = message
}