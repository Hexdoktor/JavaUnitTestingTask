import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PalindromeCheckerTest {

    @Test
    void testSimplePalindromes(){
        PalindromeChecker checker = new PalindromeChecker();

        assertTrue(checker.isPalindrome("radar"));
        assertTrue(checker.isPalindrome("level"));
        assertTrue(checker.isPalindrome("madam"));
    }

    @Test
    void testPalindromesWithPunctuationAndSpaces(){
        PalindromeChecker checker = new PalindromeChecker();

        assertTrue(checker.isPalindrome("A man, a plan, a canal, Panama"));
        assertTrue(checker.isPalindrome("No lemon, no melon"));

    }

    @Test
    void testNonPalindromes(){
        PalindromeChecker checker = new PalindromeChecker();

        assertFalse(checker.isPalindrome("Hello"));
        assertFalse(checker.isPalindrome("World"));
    }

    @Test
    void testEdgeCases(){
        PalindromeChecker checker = new PalindromeChecker();

        assertTrue(checker.isPalindrome(""));
        assertTrue(checker.isPalindrome("a"));
    }

}
