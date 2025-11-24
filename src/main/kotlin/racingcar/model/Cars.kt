package racingcar.model

import racingcar.exception.ExceptionMessage

class Cars private constructor(
    private val cars: List<Car>
) {
    init {
        validateCarCount(cars)
        validateDuplicateCarNames(cars)
    }

    fun moveAll(movingRule: MovingRule) {
        cars.forEach { car -> car.move(movingRule) }
    }

    fun findAllByPosition(position: Position): List<Car> {
        return cars.filter { car -> car.isAt(position) }
    }

    fun getMaxPosition(): Position {
        return cars.maxOfOrNull { it.position }
            ?: throw IllegalArgumentException(ExceptionMessage.NO_CARS.getMessage())
    }

    fun getCars(): List<Car> {
        return cars
    }

    private fun validateCarCount(cars: List<Car>) {
        require(cars.size >= MIN_CAR_COUNT) {
            ExceptionMessage.INVALID_CAR_COUNT_MIN.getMessage(MIN_CAR_COUNT)
        }
        require(cars.size <= MAX_CAR_COUNT) {
            ExceptionMessage.INVALID_CAR_COUNT_MAX.getMessage(MAX_CAR_COUNT)
        }
    }

    private fun validateDuplicateCarNames(cars: List<Car>) {
        val uniqueNameCount = cars
            .map { it.name }
            .distinct()
            .count()

        require(uniqueNameCount == cars.size) {
            ExceptionMessage.DUPLICATE_CAR_NAMES.getMessage()
        }
    }

    companion object {
        private const val MIN_CAR_COUNT = 2
        private const val MAX_CAR_COUNT = 10

        fun of(cars: List<Car>): Cars {
            return Cars(cars)
        }
    }
}

