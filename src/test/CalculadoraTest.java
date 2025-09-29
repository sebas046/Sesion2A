package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import pkg.Calculadora;

class CalculadoraTest {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		System.out.print("Before all");
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
		System.out.print("AFTER all");
	}

	@BeforeEach
	void setUp() throws Exception {
		System.out.print("Before EACH");
	}

	@AfterEach
	void tearDown() throws Exception {
		System.out.print("After EACH");
	}

	@Test
	void testSuma() {
		int ValorEsperado=7;
		int ValorReal= Calculadora.suma(4, 3);
		
		assertEquals(ValorEsperado, ValorReal);
		
	}

	@Test
	void testResta() {
		int ValorEsperado=2;
		int ValorReal= Calculadora.resta(4, 2);
		
		assertEquals(ValorEsperado, ValorReal);	}

	@Test
	void testMultiplicacion() {
		int ValorEsperado=14;
		int ValorReal= Calculadora.multiplicacion(7, 2);
		
		assertEquals(ValorEsperado, ValorReal);	}

	@Test
	void testDivision() {
		int ValorEsperado=1;
		int ValorReal= Calculadora.division(4, 3);
		
		assertEquals(ValorEsperado, ValorReal);	}
	
	@Test
	void testDivisionpor0() {
		int ValorEsperado=-1;
		int ValorReal= Calculadora.division(4, 0);
		
		assertEquals(ValorEsperado, ValorReal);	}

}
