package racingcar.model

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import racingcar.exception.ExceptionMessage

class RoundTest {

    @Test
    fun `라운드를 정수로 생성한다`() {
        // given
        val round = Round.of(5)

        // expected
        assertThat(round.value).isEqualTo(5)
    }

    @Test
    fun `라운드는 최소값 1로 생성할 수 있다`() {
        // given
        val round = Round.of(1)

        // expected
        assertThat(round.value).isOne
    }

    @Test
    fun `라운드는 최대값 100으로 생성할 수 있다`() {
        // given
        val round = Round.of(100)

        // expected
        assertThat(round.value).isEqualTo(100)
    }

    @Test
    fun `라운드가 0 미만이면 예외가 발생한다`() {
        // expected
        assertThatThrownBy { Round.of(0) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining(ExceptionMessage.INVALID_ROUND_MIN.getMessage(1))
    }

    @Test
    fun `라운드가 100을 초과하면 예외가 발생한다`() {
        // expected
        assertThatThrownBy { Round.of(101) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining(ExceptionMessage.INVALID_ROUND_MAX.getMessage(100))
    }

    @Test
    fun `라운드가 0보다 크면 true를 반환한다`() {
        // given
        val round = Round.of(1)

        // expected
        assertThat(round.hasNextRound()).isTrue
    }

    @Test
    fun `라운드를 1 감소시킬 수 있다`() {
        // given
        val round = Round.of(5)

        // when
        val decreased = round.decrease()

        // then
        assertThat(decreased.value).isEqualTo(4)
    }

    @Test
    fun `라운드가 0이 되면 hasNextRound는 false를 반환한다`() {
        // given
        val round = Round.of(1)

        // when
        val decreased = round.decrease()

        // then
        assertThat(decreased.hasNextRound()).isFalse
    }
}
