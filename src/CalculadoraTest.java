import static org.junit.jupiter.api.Assertions.*;

import java.beans.Transient;

import org.junit.jupiter.api.*;


public class CalculadoraTest {
    private Calculadora calc;
    @BeforeEach
    void setUP(){
        calc = new Calculadora();
    }

    @Test
    void testSoma(){
        int resultado  = calc.somar(2,3);
        assertEquals(5, resultado, "A soma de 2 + deveria ser 5");
    }

    @Test
    void testMult(){
        int resultado = calc.multiplicar(5,15);
        assertEquals(75, resultado, "A multiplicação de 5*15 deveria ser 75");
    }

    @Test
    void testSomaPositivos(){
       int resultado = calc.somar(5,3);
       assertEquals(8, resultado, "A soma de 5 e 3 deveria ser 8");
    }

    @Test
    void testSubNegativa(){
        int resultado = calc.subtrair(2,5);
        assertEquals(-3, resultado, "A subtração de 2 - 5 deveria ser -3");
    }

    @Test
    void testMultZero(){
        int resultado = calc.multiplicar(0,10);
        assertEquals(0, resultado, "A multiplicação de 0*10 deveria ser 0");
    }

    @Test
    void testDivisaoExt(){
        double resultado = calc.dividir(10,2);
        assertEquals(5.0, resultado, "A divisao de 10 por 2 deveria ser 5.0");
    }

    @Test
    void testDivisaoPorZero() {
            assertThrows(IllegalArgumentException.class, () -> 
            calc.dividir(10, 0));
    }
    
    //divisao quebrada
    @Test
    void testDivisaoQbr(){
        double resultado = calc.dividir(13, 2);
        assertEquals(6.5, resultado, "A divisão de 13 / 2 deve ser 6.5");
    }

    //sub de um num positivo com um negativo
    @Test
    void testSubPosNeg(){
        int resultado = calc.subtrair(5, -5);
        assertEquals(10, resultado, "A sub de 5 por -5 deve ser 10");
    }
}

