package racingcar

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class PositionTest {

    @Test
    fun `위치는 정수 값으로 생성된다`() {
        // given
        val position = Position(0)

        // expected
        assertThat(position.value).isEqualTo(0)
    }

    @Test
    fun `위치를 1 증가시킨다`() {
        // given
        val position = Position(3)

        // when
        val increased = position.increase()

        // then
        assertThat(increased.value).isEqualTo(4)
    }
}

