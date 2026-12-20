package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    @DisplayName("multiply: эерэг тоонууд")
    void multiplyPositive() {
        assertEquals(15, calc.multiply(3, 5));
    }

    @Test
    @DisplayName("multiply: тэгээр үржүүлэх")
    void multiplyZero() {
        assertEquals(0, calc.multiply(5, 0));
    }

    @Test
    @DisplayName("multiply: сөрөг тоо")
    void multiplyNegative() {
        assertEquals(-15, calc.multiply(-3, 5));
    }

    @Test
    @DisplayName("divide: энгийн хуваалт")
    void divideBasic() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: үлдэгдэлтэй хуваалт")
    void divideTruncatesTowardZero() {
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    @DisplayName("divide: тэгт хуваахад exception шидэх")
    void divideByZeroThrows() {
        assertThrows(
            IllegalArgumentException.class,
            () -> calc.divide(10, 0)
        );
    }

    @Test
    @DisplayName("multiply: int overflow")
    void multiplyOverflowThrows() {
        assertThrows(
            ArithmeticException.class,
            () -> calc.multiply(Integer.MAX_VALUE, 2)
        );
    }

    @Test
    @DisplayName("divide: int overflow")
    void divideOverflowThrows() {
        assertThrows(
            ArithmeticException.class,
            () -> calc.divide(Integer.MIN_VALUE, -1)
        );
    }

    @Test
    @DisplayName("percentOf: 25 нь 200-гийн 12.5 хувь")
    void percentOfFractionalResult() {
        assertEquals(12.5, calc.percentOf(25, 200), 1e-9);
    }

    @Test
    @DisplayName("percentOf: хуваарь тэг бол тэг буцаана")
    void percentOfZeroDenominator() {
        assertEquals(0.0, calc.percentOf(5, 0));
    }

    @Test
    @DisplayName("percentOf: сөрөг тооны хувийг тоймлохгүй")
    void percentOfNegativeThird() {
        assertEquals(-33.333333333, calc.percentOf(-1, 3), 1e-9);
    }

    @Test
    @DisplayName("percentOf: int төрлийн хамгийн их утгыг өөртэй нь харьцуулахад 100 хувь")
    void percentOfIntegerMaxValue() {
        assertEquals(100.0, calc.percentOf(Integer.MAX_VALUE, Integer.MAX_VALUE), 1e-9);
    }
}
