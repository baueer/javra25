/*
 * @test
 * @summary Verify JAVrA keyword resolution
 * @library /test/lib
 * @modules jdk.compiler/com.sun.tools.javac.javra.lexer
 *          jdk.compiler/com.sun.tools.javac.parser
 *          jdk.compiler/com.sun.tools.javac.util
 * @run main JavraTokensTest
 */

import com.sun.tools.javac.javra.lexer.JavraTokens;
import com.sun.tools.javac.parser.Tokens.TokenKind;
import com.sun.tools.javac.util.Context;
import com.sun.tools.javac.util.Names;

import static jdk.test.lib.Asserts.assertEquals;

public class JavraTokensTest {

    public static void main(String[] args) {
        testKnownKeyword();
        testUnknownKeyword();
        testJavaKeyword();
        testCaseSensitivity();
        testNameLookup();
    }

    private static void testKnownKeyword() {
        Context context = new Context();
        JavraTokens tokens = JavraTokens.instance(context);

        assertEquals(tokens.lookupKind("clasa"), TokenKind.CLASS);
    }

    private static void testUnknownKeyword() {
        Context context = new Context();
        JavraTokens tokens = JavraTokens.instance(context);

        assertEquals(tokens.lookupKind("Main"), TokenKind.IDENTIFIER);
    }

    private static void testJavaKeyword() {
        Context context = new Context();
        JavraTokens tokens = JavraTokens.instance(context);

        assertEquals(tokens.lookupKind("class"), TokenKind.IDENTIFIER);
    }

    private static void testCaseSensitivity() {
        Context context = new Context();
        JavraTokens tokens = JavraTokens.instance(context);

        assertEquals(tokens.lookupKind("Clasa"), TokenKind.IDENTIFIER);
        assertEquals(tokens.lookupKind("CLASA"), TokenKind.IDENTIFIER);
    }

    private static void testNameLookup() {
        Context context = new Context();
        JavraTokens tokens = JavraTokens.instance(context);
        Names names = Names.instance(context);

        assertEquals(tokens.lookupKind(names.fromString("clasa")), TokenKind.CLASS);
        assertEquals(tokens.lookupKind(names.fromString("Main")), TokenKind.IDENTIFIER);
    }
}