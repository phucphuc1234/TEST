package fpoly;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
class TestJUnit {
    @Test
    void testSetup() {
        String str = "Hello JUnit";
        assertEquals("Hello JUnit", str);
    }
}
