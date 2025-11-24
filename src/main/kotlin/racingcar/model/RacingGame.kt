package racingcar.model

class RacingGame (
    private val cars: Cars,
    private val movingRule: MovingRule,
    private var round: Round
) {
    fun playable(): Boolean {
        return round.hasNextRound()
    }

    fun play() {
        round = round.decrease()
        cars.moveAll(movingRule)
    }

    fun getRoundResult(): List<Car> {
        return cars.getCars()
    }

    fun getWinners(): List<Car> {
        val maxPosition = cars.getMaxPosition()
        return cars.findAllByPosition(maxPosition)
    }
}