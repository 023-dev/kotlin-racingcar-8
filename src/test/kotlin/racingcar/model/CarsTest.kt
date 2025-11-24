package racingcar.model

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import racingcar.exception.ExceptionMessage

class CarsTest {

    @Test
    fun `Cars를 생성할 수 있다`() {
        // given
        val carList = listOf(
            Car(Name("pobi")),
            Car(Name("woni"))
        )

        // expected
        assertDoesNotThrow {
            Cars.of(carList)
        }
    }

    @Test
    fun `자동차가 2대 미만이면 예외가 발생한다`() {
        // given
        val carList = listOf(Car(Name("pobi")))

        // expected
        assertThatThrownBy { Cars.of(carList) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining(ExceptionMessage.INVALID_CAR_COUNT_MIN.getMessage(2))
    }

    @Test
    fun `자동차가 0대이면 예외가 발생한다`() {
        // given
        val carList = emptyList<Car>()

        // expected
        assertThatThrownBy { Cars.of(carList) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining(ExceptionMessage.INVALID_CAR_COUNT_MIN.getMessage(2))
    }

    @Test
    fun `자동차가 10대를 초과하면 예외가 발생한다`() {
        // given
        val carList = (1..11).map { Car(Name("car$it")) }

        // expected
        assertThatThrownBy { Cars.of(carList) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining(ExceptionMessage.INVALID_CAR_COUNT_MAX.getMessage(10))
    }

    @Test
    fun `자동차 이름이 중복되면 예외가 발생한다`() {
        // given
        val carList = listOf(
            Car(Name("pobi")),
            Car(Name("pobi"))
        )

        // expected
        assertThatThrownBy { Cars.of(carList) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage(ExceptionMessage.DUPLICATE_CAR_NAMES.getMessage())
    }

    @Test
    fun `여러 자동차 이름이 중복되면 예외가 발생한다`() {
        // given
        val carList = listOf(
            Car(Name("pobi")),
            Car(Name("woni")),
            Car(Name("pobi")),
            Car(Name("jun"))
        )

        // expected
        assertThatThrownBy { Cars.of(carList) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage(ExceptionMessage.DUPLICATE_CAR_NAMES.getMessage())
    }

    @Test
    fun `모든 자동차를 이동시킬 수 있다`() {
        // given
        val carList = listOf(
            Car(Name("pobi")),
            Car(Name("woni"))
        )
        val cars = Cars.of(carList)
        val alwaysMovable = MovingRule { true }

        // when
        cars.moveAll(alwaysMovable)

        // then
        carList.forEach { car ->
            assertThat(car.position.value).isEqualTo(1)
        }
    }

    @Test
    fun `이동 불가능한 경우 자동차가 정지한다`() {
        // given
        val carList = listOf(
            Car(Name("pobi")),
            Car(Name("woni")),
            Car(Name("jun"))
        )
        val cars = Cars.of(carList)
        val neverMovable = MovingRule { false }

        // when
        cars.moveAll(neverMovable)

        // then
        carList.forEach { car ->
            assertThat(car.position.value).isEqualTo(0)
        }
    }

    @Test
    fun `특정 위치의 자동차들을 찾을 수 있다`() {
        // given
        val car1 = Car(Name("pobi"), Position(3))
        val car2 = Car(Name("woni"), Position(3))
        val car3 = Car(Name("jun"), Position(5))
        val cars = Cars.of(listOf(car1, car2, car3))

        // when
        val result = cars.findAllByPosition(Position(3))

        // then
        assertThat(result).hasSize(2)
        assertThat(result).containsExactlyInAnyOrder(car1, car2)
    }

    @Test
    fun `최대 위치를 구할 수 있다`() {
        // given
        val car1 = Car(Name("pobi"), Position(3))
        val car2 = Car(Name("woni"), Position(5))
        val car3 = Car(Name("jun"), Position(2))
        val cars = Cars.of(listOf(car1, car2, car3))

        // when
        val maxPosition = cars.getMaxPosition()

        // then
        assertThat(maxPosition).isEqualTo(Position(5))
    }

    @Test
    fun `최대 위치에 있는 자동차들을 찾을 수 있다`() {
        // given
        val car1 = Car(Name("pobi"), Position(5))
        val car2 = Car(Name("woni"), Position(3))
        val car3 = Car(Name("jun"), Position(5))
        val cars = Cars.of(listOf(car1, car2, car3))

        // when
        val maxPosition = cars.getMaxPosition()
        val winners = cars.findAllByPosition(maxPosition)

        // then
        assertThat(winners).hasSize(2)
        assertThat(winners).containsExactlyInAnyOrder(car1, car3)
    }
}

