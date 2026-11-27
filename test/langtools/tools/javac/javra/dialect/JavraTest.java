/*
 * @test
 * @summary Verify JAVrA dialect configuration and context isolation
 * @library /test/lib
 * @modules jdk.compiler/com.sun.tools.javac.javra.dialect
 *          jdk.compiler/com.sun.tools.javac.util
 * @run main JavraTest
 */

import com.sun.tools.javac.javra.dialect.Javra;
import com.sun.tools.javac.util.Context;
import com.sun.tools.javac.util.Options;

import static jdk.test.lib.Asserts.assertFalse;
import static jdk.test.lib.Asserts.assertTrue;

public class JavraTest {

    public static void main(String[] args) {
        testDisabledByDefault();
        testEnabledExplicitly();
        testSameContextInstance();
        testDifferentContextInstances();
        testContextIsolation();
    }

    private static void testDisabledByDefault() {
        Context context = new Context();
        Options.instance(context).initialize();

        Javra javra = Javra.instance(context);

        assertFalse(javra.isEnabled());
    }

    private static void testEnabledExplicitly() {
        Context context = new Context();
        Options.instance(context).put("javra", "javra");

        Javra javra = Javra.instance(context);

        assertTrue(javra.isEnabled());
    }

    private static void testSameContextInstance() {
        Context context = new Context();

        Javra first = Javra.instance(context);
        Javra second = Javra.instance(context);

        assertTrue(first == second);
    }

    private static void testDifferentContextInstances() {
        Context firstContext = new Context();
        Context secondContext = new Context();

        Javra first = Javra.instance(firstContext);
        Javra second = Javra.instance(secondContext);

        assertTrue(first != second);
    }

    private static void testContextIsolation() {
        Context enabledContext = new Context();
        Context disabledContext = new Context();

        Options.instance(enabledContext).put("javra", "javra");
        Options.instance(disabledContext).initialize();

        Javra enabled = Javra.instance(enabledContext);
        Javra disabled = Javra.instance(disabledContext);

        assertTrue(enabled.isEnabled());
        assertFalse(disabled.isEnabled());
    }
}