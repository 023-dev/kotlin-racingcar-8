package racingcar.model

import camp.nextstep.edu.missionutils.Randoms

class RandomMovingRule private constructor() : MovingRule {

    override fun movable(): Boolean {
        val randomNumber = getRandomNumber()
        return MOVABLE_NUMBER <= randomNumber
    }

    private fun getRandomNumber(): Int {
        return Randoms.pickNumberInRange(RANDOM_MIN_VALUE, RANDOM_MAX_NUMBER)
    }

    companion object {
        private const val MOVABLE_NUMBER = 4
        private const val RANDOM_MAX_NUMBER = 9
        private const val RANDOM_MIN_VALUE = 0

        fun create(): RandomMovingRule {
            return RandomMovingRule()
        }
    }
}

