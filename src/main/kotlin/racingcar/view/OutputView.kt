package racingcar.view

import racingcar.Car
import racingcar.Cars

class OutputView {

    fun printCarNamesPrompt() {
        println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)")
    }

    fun printRoundPrompt() {
        println("시도할 회수는 몇회인가요?")
    }

    fun printResultTitle() {
        println()
        println("실행 결과")
    }

    fun printRoundResult(cars: List<Car>) {
        cars.forEach { car ->
            println("${car.name.value} : ${"-".repeat(car.position.value)}")
        }
        println()
    }

    fun printWinners(winners: List<Car>) {
        val winnerNames = winners.joinToString(", ") { it.name.value }
        println("최종 우승자 : $winnerNames")
    }
}

