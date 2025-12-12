import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import solid.finocio.practicas.Calculator;
import solid.finocio.practicas.DivisionByZeroException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {

    Calculator calculator = new Calculator();


    @BeforeEach
    public void setUp() {
        calculator = new Calculator();
    }

    @Test
    public void testMultiply() {
        assertEquals(4.6, calculator.multiply(2.0, 2.3));
    }

    @Test
    public void testDivision() {
        assertEquals(3.0, calculator.divide(6.0, 2.0));
    }

    @Test
    public void testInvalidDivision() {
        assertThrows(DivisionByZeroException.class, () -> {
            calculator.divide(6.0, 0.0);
        });
    }
    @Test
    public void testPositionAbs() {
        assertEquals(3.0, calculator.abs(3.0));
    }

    @Test
    public void testNegativeAbs() {
        assertEquals(3.0, calculator.abs(-3.0));
    }

}
