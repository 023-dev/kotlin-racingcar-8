package racingcar.model

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class RacingGameTest {

    @Test
    fun `경주를 생성한다`() {
        // given
        val cars = Cars.of(listOf(Car(Name("pobi")), Car(Name("woni"))))
        val round = Round.of(5)
        val movingRule = MovingRule { true }

        // when
        val game = RacingGame(cars, movingRule, round)

        // then
        assertThat(game).isNotNull
    }

    @Test
    fun `라운드가 남아있으면 true를 반환한다`() {
        // given
        val cars = Cars.of(listOf(Car(Name("pobi")), Car(Name("woni"))))
        val round = Round.of(3)
        val movingRule = MovingRule { true }
        val game = RacingGame(cars, movingRule, round)

        // expected
        assertThat(game.playable()).isTrue
    }

    @Test
    fun `라운드가 남아있지 않으면 False를 반환한다`() {
        // given
        val cars = Cars.of(listOf(Car(Name("pobi")), Car(Name("woni"))))
        val round = Round.of(1)
        val movingRule = MovingRule { true }
        val game = RacingGame(cars, movingRule, round)

        // when
        game.play()

        // then
        assertThat(game.playable()).isFalse
    }

    @Test
    fun `플레이하면 모든 자동차가 이동한다`() {
        // given
        val car1 = Car(Name("pobi"))
        val car2 = Car(Name("woni"))
        val cars = Cars.of(listOf(car1, car2))
        val round = Round.of(1)
        val alwaysMovable = MovingRule { true }
        val game = RacingGame(cars, alwaysMovable, round)

        // when
        game.play()

        // then
        assertThat(car1.position.value).isEqualTo(1)
        assertThat(car2.position.value).isEqualTo(1)
    }

    @Test
    fun `플레이하면 라운드가 감소한다`() {
        // given
        val cars = Cars.of(listOf(Car(Name("pobi")), Car(Name("woni"))))
        val round = Round.of(3)
        val movingRule = MovingRule { true }
        val game = RacingGame(cars, movingRule, round)

        // when
        game.play()

        // then
        assertThat(game.playable()).isTrue
        game.play()
        assertThat(game.playable()).isTrue
        game.play()
        assertThat(game.playable()).isFalse
    }

    @Test
    fun `현재 자동차 리스트를 반환한다`() {
        // given
        val car1 = Car(Name("pobi"))
        val car2 = Car(Name("woni"))
        val cars = Cars.of(listOf(car1, car2))
        val round = Round.of(1)
        val game = RacingGame(cars, MovingRule { true }, round)

        // when
        val result = game.getRoundResult()

        // then
        assertThat(result).hasSize(2)
        assertThat(result).containsExactly(car1, car2)
    }

    @Test
    fun `최대 위치의 자동차들을 반환한다`() {
        // given
        val car1 = Car(Name("pobi"), Position(5))
        val car2 = Car(Name("woni"), Position(3))
        val car3 = Car(Name("jun"), Position(5))
        val cars = Cars.of(listOf(car1, car2, car3))
        val round = Round.of(1)
        val game = RacingGame(cars, MovingRule { false }, round)

        // when
        val winners = game.getWinners()

        // then
        assertThat(winners).hasSize(2)
        assertThat(winners).containsExactlyInAnyOrder(car1, car3)
    }
}
