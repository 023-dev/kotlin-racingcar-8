package racingcar

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

class CarTest {

    @Test
    fun `자동차는 이름으로 생성한다`() {
        val name = Name("pobi")
        assertDoesNotThrow {
            Car(name)
        }
    }

    @ParameterizedTest
    @ValueSource(strings = ["1", "12", "123", "1234", "12345"])
    fun `자동차 이름은 5자 이하여야 한다`(value: String) {
        val name = Name(value)
        assertDoesNotThrow {
            Car(name)
        }
    }

    @Test
    fun `자동차 이름이 5자를 초과하면 예외가 발생한다`() {
        val name = Name("123456")
        assertThatThrownBy { Car(name) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage("자동차 이름은 5자 이하여야 합니다.")
    }

    @Test
    fun `자동차는 초기 위치 0으로 생성된다`() {
        val name = Name("pobi")
        val car = Car(name)
        assertThat(car.position.value).isEqualTo(0)
    }
}