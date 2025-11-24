package racingcar.view

import camp.nextstep.edu.missionutils.Console
import racingcar.dto.CarNamesRequest
import racingcar.dto.RoundRequest

class InputView {

    fun requestCarNames(): CarNamesRequest {
        val input = readInput()
        return CarNamesRequest.of(input)
    }

    fun requestRound(): RoundRequest {
        val input = readInput()
        return RoundRequest.of(input)
    }

    private fun readInput(): String {
        return Console.readLine().trim()
    }
}

