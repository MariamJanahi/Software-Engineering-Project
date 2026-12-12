import org.junit.jupiter.api.Test;
import presentation.main;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for the {@link main} console presentation layer.
 */
public class mainTest {

    /**
     * Runs {@link main#main(String[])} with simulated standard input and returns captured output.
     *
     * @param simulatedInput input lines fed to {@code System.in}
     * @return captured standard output text
     */
    private String runWithInput(String simulatedInput) {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(simulatedInput.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            main.main(new String[0]);
            return output.toString(StandardCharsets.UTF_8);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }

    /**
     * Verifies that {@link main} can be instantiated.
     */
    @Test
    public void testMainClassInstantiation() {
        main presentationApp = new main();
        assertNotNull(presentationApp, "The main application class should instantiate successfully.");
    }

    /**
     * Verifies selecting option 5 exits cleanly with a goodbye message.
     */
    @Test
    public void testExitOption() {
        String consoleOutput = runWithInput("5\n");
        assertTrue(consoleOutput.contains("Exiting application. Goodbye!"));
    }

    /**
     * Verifies adding a valid book via menu option 1 prints the confirmation message.
     */
    @Test
    public void testAddBookThroughMenu() {
        String input = String.join("\n",
                "1",
                "10",
                "Dune",
                "Frank Herbert",
                "Sci-Fi",
                "Reading",
                "5"
        ) + "\n";

        String consoleOutput = runWithInput(input);
        assertTrue(consoleOutput.contains("Book added successfully!"));
    }
}
