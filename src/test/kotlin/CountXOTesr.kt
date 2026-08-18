import org.example.abc
import org.example.countXO
import org.junit.jupiter.api.*

class CountXOTesr {
    @Test
    @DisplayName("Teste método xxoo")
    fun testCountXO() {
        Assertions.assertTrue(countXO("xxoo"))
        Assertions.assertTrue(countXO("xXoo"))
        Assertions.assertTrue(countXO("xxOo"))
        Assertions.assertFalse(countXO("xxoox"))

        Assertions.assertAll(//Usando assertAll verificamos todos os testes de uma vez e verificamos depois quais deram erro .
            { Assertions.assertFalse(countXO("xxooX")) },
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

    @Test
    fun rodaBaseadoEmCondicao(){
        Assumptions.assumeTrue(countXO("xxoo"))

        Assertions.assertEquals(true, countXO("xxoo"))
    }

    @Test
    fun lancaExcessao(){
        assertThrows <IndexOutOfBoundsException> {
            abc()
        }
    }
    @Test
    fun testNotNull() {
        Assertions.assertNotNull(countXO("hwerhrtehert"))
    }


}