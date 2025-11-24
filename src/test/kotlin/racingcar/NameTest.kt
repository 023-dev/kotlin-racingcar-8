package racingcar.model

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import racingcar.Name

class NameTest {

    @Test
    fun `자동차는 이름을 문자열로 생성한다` () {
        assertDoesNotThrow {
            Name("pobi")
        }
    }
}
