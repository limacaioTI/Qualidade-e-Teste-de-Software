package calculadora;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Testes da classe Calculadora")
public class CalculadoraTest {

    private Calculadora calc;

    @BeforeEach
    public void inicializa() {
        calc = new Calculadora();
    }

    // =========================
    // TESTES DA SOMA
    // =========================

    @Test
    @DisplayName("Deve somar dois números positivos")
    public void testSomaDoisNumerosPositivos() {
        assertEquals(9, calc.soma(4, 5));
    }

    @Test
    @DisplayName("Deve somar números negativos")
    public void testSomaNumerosNegativos() {
        assertEquals(-9, calc.soma(-4, -5));
    }

    @Test
    @DisplayName("Deve somar número positivo com negativo")
    public void testSomaPositivoComNegativo() {
        assertEquals(1, calc.soma(5, -4));
    }

    @Test
    @DisplayName("Deve somar com zero")
    public void testSomaComZero() {
        assertEquals(5, calc.soma(5, 0));
    }

    // =========================
    // TESTES DA SUBTRAÇÃO
    // =========================

    @Test
    @DisplayName("Deve subtrair dois números positivos")
    public void testSubtracaoDoisNumerosPositivos() {
        assertEquals(5, calc.subtracao(10, 5));
    }

    @Test
    @DisplayName("Deve subtrair números negativos")
    public void testSubtracaoNumerosNegativos() {
        assertEquals(1, calc.subtracao(-4, -5));
    }

    @Test
    @DisplayName("Deve subtrair número negativo de positivo")
    public void testSubtracaoNegativoDePositivo() {
        assertEquals(9, calc.subtracao(4, -5));
    }

    @Test
    @DisplayName("Deve subtrair zero")
    public void testSubtracaoComZero() {
        assertEquals(10, calc.subtracao(10, 0));
    }

    // =========================
    // TESTES DA MULTIPLICAÇÃO
    // =========================

    @Test
    @DisplayName("Deve multiplicar dois números positivos")
    public void testMultiplicacaoDoisNumerosPositivos() {
        assertEquals(20, calc.multiplicacao(4, 5));
    }

    @Test
    @DisplayName("Deve multiplicar números negativos")
    public void testMultiplicacaoNumerosNegativos() {
        assertEquals(20, calc.multiplicacao(-4, -5));
    }

    @Test
    @DisplayName("Deve multiplicar positivo por negativo")
    public void testMultiplicacaoPositivoPorNegativo() {
        assertEquals(-20, calc.multiplicacao(4, -5));
    }

    @Test
    @DisplayName("Multiplicação por zero deve retornar zero")
    public void testMultiplicacaoPorZero() {
        assertEquals(0, calc.multiplicacao(10, 0));
    }

    // =========================
    // TESTES DA DIVISÃO
    // =========================

    @Test
    @DisplayName("Deve dividir dois números")
    public void testDivisaoDoisNumeros() {
        assertEquals(2, calc.divisao(8, 4));
    }

    @Test
    @DisplayName("Deve realizar divisão com números negativos")
    public void testDivisaoNumerosNegativos() {
        assertEquals(2, calc.divisao(-8, -4));
    }

    @Test
    @DisplayName("Deve realizar divisão de positivo por negativo")
    public void testDivisaoPositivoPorNegativo() {
        assertEquals(-2, calc.divisao(8, -4));
    }

    @Test
    @DisplayName("Divisão por zero deve lançar ArithmeticException")
    public void testDivisaoPorZero() {
        assertThrows(
            ArithmeticException.class,
            () -> calc.divisao(8, 0)
        );
    }

    // =========================
    // TESTES DA SOMATÓRIA
    // =========================

    @Test
    @DisplayName("Deve calcular a somatória de 0 até 5")
    public void testSomatoriaAteCinco() {
        assertEquals(15, calc.somatoria(5));
    }

    @Test
    @DisplayName("Somatória de zero deve retornar zero")
    public void testSomatoriaZero() {
        assertEquals(0, calc.somatoria(0));
    }

    @Test
    @DisplayName("Somatória de número negativo deve retornar zero")
    public void testSomatoriaNumeroNegativo() {
        assertEquals(0, calc.somatoria(-5));
    }

    @Test
    @DisplayName("Deve calcular somatória de número maior")
    public void testSomatoriaNumeroMaior() {
        assertEquals(55, calc.somatoria(10));
    }

    // =========================
    // TESTES DO ehPositivo
    // =========================

    @Test
    @DisplayName("Número positivo deve retornar true")
    public void testEhPositivoComNumeroPositivo() {
        assertTrue(calc.ehPositivo(10));
    }

    @Test
    @DisplayName("Zero deve ser considerado positivo")
    public void testEhPositivoComZero() {
        assertTrue(calc.ehPositivo(0));
    }

    @Test
    @DisplayName("Número negativo deve retornar false")
    public void testEhPositivoComNumeroNegativo() {
        assertFalse(calc.ehPositivo(-10));
    }

    // =========================
    // TESTES DO COMPARA
    // =========================

    @Test
    @DisplayName("Deve retornar 0 quando os números são iguais")
    public void testComparaNumerosIguais() {
        assertEquals(0, calc.compara(5, 5));
    }

    @Test
    @DisplayName("Deve retornar 1 quando o primeiro número é maior")
    public void testComparaPrimeiroMaior() {
        assertEquals(1, calc.compara(10, 5));
    }

    @Test
    @DisplayName("Deve retornar -1 quando o primeiro número é menor")
    public void testComparaPrimeiroMenor() {
        assertEquals(-1, calc.compara(5, 10));
    }

    @Test
    @DisplayName("Deve comparar números negativos")
    public void testComparaNumerosNegativos() {
        assertEquals(1, calc.compara(-5, -10));
    }

    @Test
    @DisplayName("Deve comparar números negativos diferentes")
    public void testComparaNegativoMenor() {
        assertEquals(-1, calc.compara(-10, -5));
    }
}