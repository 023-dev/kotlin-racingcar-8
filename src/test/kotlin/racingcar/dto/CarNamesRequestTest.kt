package racingcar.dto

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import racingcar.exception.ExceptionMessage

class CarNamesRequestTest {

    @Test
    fun `쉼표로 구분된 자동차 이름을 파싱할 수 있다`() {
        // given
        val input = "pobi,woni,jun"

        // when
        val request = CarNamesRequest.of(input)

        // then
        assertThat(request.carNames).hasSize(3)
        assertThat(request.carNames).containsExactly("pobi", "woni", "jun")
    }

    @Test
    fun `공백이 포함된 이름을 trim하여 파싱한다`() {
        // given
        val input = " pobi , woni , jun "

        // when
        val request = CarNamesRequest.of(input)

        // then
        assertThat(request.carNames).containsExactly("pobi", "woni", "jun")
    }

    @Test
    fun `빈 문자열이 포함되면 필터링한다`() {
        // given
        val input = "pobi,,woni"

        // when
        val request = CarNamesRequest.of(input)

        // then
        assertThat(request.carNames).hasSize(2)
        assertThat(request.carNames).containsExactly("pobi", "woni")
    }

    @Test
    fun `입력이 빈 문자열이면 예외가 발생한다`() {
        // given
        val input = ""

        // expected
        assertThatThrownBy { CarNamesRequest.of(input) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining(ExceptionMessage.EMPTY_INPUT.getMessage())
    }

    @Test
    fun `입력이 공백만 있으면 예외가 발생한다`() {
        // given
        val input = "   "

        // expected
        assertThatThrownBy { CarNamesRequest.of(input) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining(ExceptionMessage.EMPTY_INPUT.getMessage())
    }
}
