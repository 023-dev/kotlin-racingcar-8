package racingcar

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow

class CarTest {

    @Test
    fun `자동차는 이름으로 생성한다`() {
        val name = Name("pobi")
        assertDoesNotThrow {
            Car(name)
        }
    }
}