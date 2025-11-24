package racingcar.controller

import racingcar.*
import racingcar.model.Car
import racingcar.model.Cars
import racingcar.model.MovingRule
import racingcar.model.Name
import racingcar.model.RandomMovingRule
import racingcar.model.Round
import racingcar.model.RacingGame
import racingcar.view.InputView
import racingcar.view.OutputView

class RacingGameController(
    private val inputView: InputView,
    private val outputView: OutputView
) {

    fun run() {
        val cars = getCars()
        val round = getRounds()
        val movingRule = getMovingRule()

        val racingGame = RacingGame(cars, movingRule, round)
        outputView.printResultTitle()

        while (racingGame.playable()) {
            racingGame.play()
            outputView.printRoundResult(racingGame.getRoundResult())
        }

        outputView.printWinners(racingGame.getWinners())
    }

    private fun getCars(): Cars {
        outputView.printCarNamesPrompt()
        val carList = inputView.requestCarNames()
            .carNames
            .map { Name(it) }
            .map { Car(it) }
        return Cars.of(carList)
    }

    private fun getRounds(): Round {
        outputView.printRoundPrompt()
        val round = inputView.requestRound().round
        return Round.of(round)
    }

    private fun getMovingRule(): MovingRule {
        return RandomMovingRule.create()
    }
}

