import org.example.Calculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTests {
    @Test
    void testAdd() {
        Calculator calculator = new Calculator();
        assertEquals(10, calculator.add(5,5), "5+5=10");
    }
    @Test
    void testSubstract() {
        Calculator calculator = new Calculator();
        assertEquals(10, calculator.substract(20,10), "20-10=10");
    }
    @Test
    void testMultiplication() {
        Calculator calculator = new Calculator();
        assertEquals(10, calculator.multiplication(2,5), "2*5=10");
    }
    @Test
    void testDivision() {
        Calculator calculator = new Calculator();
        assertEquals(10, calculator.division(20,2), "20/2=10");
        assertEquals(0, calculator.division(20,0), "0");
    }
}
