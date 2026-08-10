package calculadora;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Classe para teste da calculadora")
public class CalculadoraTest {
	
	private Calculadora calc;
	
	@BeforeEach
	public void inicializa() {
		calc = new Calculadora();
	}
	
	@DisplayName("Testa a soma de dois n�meros")
	@Test
	public void testSomaDoisNumeros() {
		int soma = calc.soma(4, 5);		
		Assertions.assertEquals(9, soma);		
	}
	
	@Test
	public void testDivisaoDoisNumeros() {
		int divisao = calc.divisao(8, 4);
		assertTrue(divisao == 2);
	}
	
	@Test
	public void testDivisaoPorZero() {
		try {
			int divisao = calc.divisao(8, 0);
			fail("Exce��o n�o lan�ada");
		}catch (ArithmeticException e) {
			assertEquals("/ by zero", e.getMessage());
		}		
	}
	
	@Test
	public void testDivisaoPorZeroComAssertThrows() {
		assertThrows(ArithmeticException.class,
				() -> calc.divisao(8, 0));
	}
	@Test
	public void testSoma() {
		int soma = calc.soma(23, 5);
		assertEquals(28, soma);
	}
	@Test
	public void testSubtracao() {
		int subtracao = calc.subtracao(23, 5);
		assertEquals(18, subtracao);
	}
	@Test
	public void testMultiplicacao() {
		int multiplicacao = calc.multiplicacao(23, 5);
		assertEquals(115, multiplicacao);
	}
	@Test
	public void testDivisao() {
		int divisao = calc.divisao(20, 5);
		assertEquals(4, divisao);
	}
	@Test
	public void testSomatoria() {
		int somatoria = calc.somatoria(3);
		assertEquals(6, somatoria);
				
	}
	@Test
	public void testEhPositivo() {
		assertTrue(calc.ehPositivo(23));
	}
	@Test
	public void testCompara() {
		assertEquals(0, calc.compara(23, 23));
		assertEquals(1, calc.compara(23, 22));
	}

}
