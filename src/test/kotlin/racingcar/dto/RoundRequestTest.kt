package racingcar.dto

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource
import racingcar.exception.ExceptionMessage.EMPTY_INPUT
import racingcar.exception.ExceptionMessage.INVALID_NUMBER

class RoundRequestTest {

    @Test
    fun `정수 문자열을 Round로 변환할 수 있다`() {
        // given
        val input = "5"

        // when
        val request = RoundRequest.of(input)

        // then
        assertThat(request.round).isEqualTo(5)
    }

    @ParameterizedTest
    @ValueSource(strings = ["1", "10", "100", "999"])
    fun `양수 문자열을 Round로 변환할 수 있다`(input: String) {
        // when
        val request = RoundRequest.of(input)

        // then
        assertThat(request.round).isEqualTo(input.toInt())
    }

    @Test
    fun `0을 입력할 수 있다`() {
        // given
        val input = "0"

        // when
        val request = RoundRequest.of(input)

        // then
        assertThat(request.round).isEqualTo(0)
    }

    @Test
    fun `입력이 빈 문자열이면 예외가 발생한다`() {
        // given
        val input = ""

        // expected
        assertThatThrownBy { RoundRequest.of(input) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage(EMPTY_INPUT.getMessage())
    }

    @Test
    fun `입력이 공백만 있으면 예외가 발생한다`() {
        // given
        val input = "   "

        // expected
        assertThatThrownBy { RoundRequest.of(input) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage(EMPTY_INPUT.getMessage())
    }

    @Test
    fun `숫자가 아닌 문자열이면 예외가 발생한다`() {
        // given
        val input = "abc"

        // expected
        assertThatThrownBy { RoundRequest.of(input) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage(INVALID_NUMBER.getMessage())
    }

    @Test
    fun `소수점이 포함된 문자열이면 예외가 발생한다`() {
        // given
        val input = "3.14"

        // expected
        assertThatThrownBy { RoundRequest.of(input) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage(INVALID_NUMBER.getMessage())
    }

    @Test
    fun `음수를 입력하면 숫자로 파싱된다`() {
        // given
        val input = "-5"

        // when
        val request = RoundRequest.of(input)

        // then
        assertThat(request.round).isEqualTo(-5)
    }

    @Test
    fun `공백이 포함된 숫자 문자열이면 예외가 발생한다`() {
        // given
        val input = "5 5"

        // expected
        assertThatThrownBy { RoundRequest.of(input) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage(INVALID_NUMBER.getMessage())
    }
}

