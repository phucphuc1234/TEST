package fpoly;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;
class MathUtilsTest {
    private final MathUtils utils = new MathUtils();
    @ParameterizedTest(name = "isPrime({0}) = {1}")
    @CsvSource({
        "2, true", "3, true", "5, true", "13, true", "97, true",
        "-5, false", "0, false", "1, false", "4, false", "100, false"
    })
    void testIsPrime(int n, boolean expected) {
        assertEquals(expected, utils.isPrime(n));
    }
    @ParameterizedTest(name = "max({0},{1},{2}) = {3}")
    @CsvSource({
        "1, 2, 3, 3", "9, 2, 3, 9", "1, 8, 3, 8",
        "-1, -2, -3, -1", "5, 5, 5, 5"
    })
    void testMax(int a, int b, int c, int expected) {
        assertEquals(expected, utils.max(a, b, c));
    }
}
