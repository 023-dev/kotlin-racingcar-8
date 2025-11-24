package racingcar.model

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

class CarTest {

    @ParameterizedTest
    @ValueSource(strings = ["1", "12", "123", "1234", "12345"])
    fun `자동차 이름은 5자 이하여야 한다`(value: String) {
        // given
        val name = Name(value)

        // expected
        assertDoesNotThrow {
            Car(name)
        }
    }

    @Test
    fun `자동차 이름이 5자를 초과하면 예외가 발생한다`() {
        // given
        val name = Name("123456")

        // expected
        assertThatThrownBy { Car(name) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage("자동차 이름은 5자 이하여야 합니다.")
    }

    @Test
    fun `자동차는 초기 위치 0으로 생성된다`() {
        // given
        val name = Name("pobi")

        // when
        val car = Car(name)

        // then
        assertThat(car.position.value).isEqualTo(0)
    }

    @Test
    fun `이동 가능한 경우 자동차가 전진한다`() {
        // given
        val car = Car(Name("pobi"))
        val alwaysMovable = MovingRule { true }

        // when
        car.move(alwaysMovable)

        // then
        assertThat(car.position.value).isEqualTo(1)
    }

    @Test
    fun `이동 불가능한 경우 자동차가 정지한다`() {
        // given
        val car = Car(Name("pobi"))
        val neverMovable = MovingRule { false }

        // when
        car.move(neverMovable)

        // then
        assertThat(car.position.value).isEqualTo(0)
    }

    @Test
    fun `여러 번 이동 가능한 경우 위치가 누적된다`() {
        // given
        val car = Car(Name("pobi"))
        val alwaysMovable = MovingRule { true }

        // when
        car.move(alwaysMovable)
        car.move(alwaysMovable)
        car.move(alwaysMovable)

        // then
        assertThat(car.position.value).isEqualTo(3)
    }

    @Test
    fun `RandomMovingRule로 자동차를 이동할 수 있다`() {
        // given
        val car = Car(Name("pobi"))
        val randomRule = RandomMovingRule.create()

        // when
        car.move(randomRule)

        // then
        assertThat(car.position.value).isGreaterThanOrEqualTo(0)
    }

    @Test
    fun `특정 위치에 있는지 확인할 수 있다`() {
        // given
        val car = Car(Name("pobi"), Position(3))

        // expected
        assertThat(car.isAt(Position(3))).isTrue
        assertThat(car.isAt(Position(5))).isFalse
    }
}