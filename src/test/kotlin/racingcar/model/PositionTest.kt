package racingcar.model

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

    @Test
    fun `같은 값을 가진 위치는 동등하다`() {
        // given
        val position1 = Position(5)
        val position2 = Position(5)

        // expected
        assertThat(position1).isEqualTo(position2)
    }

    @Test
    fun `위치는 서로 비교할 수 있다`() {
        // given
        val position1 = Position(3)
        val position2 = Position(5)
        val position3 = Position(5)

        // expected
        assertThat(position1.compareTo(position2)).isLessThan(0)
        assertThat(position2.compareTo(position1)).isGreaterThan(0)
        assertThat(position2.compareTo(position3)).isZero
    }
}
