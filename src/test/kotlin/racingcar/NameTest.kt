package racingcar.model

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.NullSource
import org.junit.jupiter.params.provider.ValueSource
import racingcar.ExceptionMessage.INVALID_NAME_LENGTH
import racingcar.Name

class NameTest {

    @Test
    fun `이름은 문자열로 생성한다`() {
        // expected
        assertDoesNotThrow {
            Name("pobi")
        }
    }

    @ParameterizedTest
    @ValueSource(strings = ["", " ", "\n"])
    fun `이름은 공백일 경우 예외가 발생한다`(value: String) {
        // given
        val exception = assertThrows<IllegalArgumentException> {
            Name(value)
        }

        // expected
        assertEquals(INVALID_NAME_LENGTH.getMessage(), exception.message)
    }
}
