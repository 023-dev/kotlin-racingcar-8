package racingcar.exception

enum class ExceptionMessage(private val message: String) {
    INVALID_NAME_LENGTH("이름은 1자 이상이어야 한다."),
    INVALID_CAR_NAME_LENGTH("자동차 이름은 %d자 이하여야 합니다."),
    INVALID_CAR_COUNT_MIN("경주를 하기 위해서는 자동차가 최소 %d대 이상 있어야해요."),
    INVALID_CAR_COUNT_MAX("자동차는 최대 %d대까지 생성할 수 있어요."),
    DUPLICATE_CAR_NAMES("자동차 이름은 중복될 수 없어요."),
    NO_CARS("자동차를 생성해주세요."),
    EMPTY_INPUT("값을 입력해주세요."),
    INVALID_NUMBER("숫자를 입력해주세요."),
    INVALID_ROUND_MIN("시도할 횟수는 최소 %d번 이상이어야 해요."),
    INVALID_ROUND_MAX("시도할 횟수는 최대 %d번까지 가능해요.");

    fun getMessage(): String = message
    fun getMessage(vararg args: Any): String = message.format(*args)
}