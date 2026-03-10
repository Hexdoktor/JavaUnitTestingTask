import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StringManipulatorTest {

    @Test
    void testConcatenate(){
        StringManipulator sm = new StringManipulator();
        assertEquals("HelloWorld", sm.concatenate("Hello", "World"));
        assertEquals("abc", sm.concatenate("a","bc"));
    }

    @Test
    void testFindLength(){
        StringManipulator sm =  new StringManipulator();
        assertEquals(5, sm.findLength("Hello"));
        assertEquals(0, sm.findLength(""));
    }

    @Test
    void testConverToUpperCase(){
        StringManipulator sm = new StringManipulator();
        assertEquals("HELLO", sm.converToUpperCase("hello"));
        assertEquals("123ABC", sm.converToUpperCase("123abc"));
    }

    @Test
    void testConverToLowerCase(){
        StringManipulator sm = new StringManipulator();
        assertEquals("hello", sm.convertToLowerCase("HELLO"));
        assertEquals("abc123", sm.convertToLowerCase("ABC123"));
    }

    @Test
    void testContainsSubString(){
        StringManipulator sm = new StringManipulator();
        assertTrue(sm.containsSubString("Hello World", "World"));
        assertFalse(sm.containsSubString("Hello", "xyz"));
    }
}
