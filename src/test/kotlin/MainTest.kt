import org.example.countXO
import org.junit.jupiter.api.*

class MainTest {
    @Test
    @DisplayName("Teste método xxoo")
    fun testCountXO() {
        Assertions.assertTrue(countXO("xxoo"))
        Assertions.assertTrue(countXO("xXoo"))
        Assertions.assertTrue(countXO("xxOo"))
        Assertions.assertTrue(countXO("xxoox"))

        Assertions.assertAll(
            { Assertions.assertTrue(countXO("xxoox")) },
            { Assertions.assertTrue(countXO("xxoo")) },
            { Assertions.assertTrue(countXO("xxOo")) },
            { Assertions.assertTrue(countXO("Xxoo")) })
    }

    @Test
    @Disabled
    fun naoImplementado() {

    }

    @Test
    fun assumption() {
        Assumptions.assumeTrue(countXO("xxoo"))

        Assertions.assertTrue(countXO("xxoo"))
    }


}