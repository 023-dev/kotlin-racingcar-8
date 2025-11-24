package racingcar.strategy

import camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.RepeatedTest
import org.junit.jupiter.api.Test
import racingcar.MovingRule
import racingcar.RandomMovingRule

class RandomMovingRuleTest {

    @Test
    fun `RandomMovingRule을 생성할 수 있다`() {
        val rule = RandomMovingRule.create()
        assertThat(rule).isNotNull
    }

    @Test
    fun `무작위 값이 4이상 반환 시 전진 가능`() {
        assertRandomNumberInRangeTest(
            {
                // given
                val rule = RandomMovingRule.create()

                // expected
                assertThat(rule.movable()).isTrue
            },
            4, 5, 6, 7, 8, 9
        )
    }

    @Test
    fun `무작위 값이 3이하 반환 시 전진 불가능`() {
        assertRandomNumberInRangeTest(
            {
                // given
                val rule = RandomMovingRule.create()

                // expected
                assertThat(rule.movable()).isFalse
            },
            0, 1, 2, 3
        )
    }

    @Test
    fun `무작위 값이 경계값인 4 반환 시 전진 가능`() {
        assertRandomNumberInRangeTest(
            {
                // given
                val rule = RandomMovingRule.create()

                // expected
                assertThat(rule.movable()).isTrue
            },
            4
        )
    }
}

