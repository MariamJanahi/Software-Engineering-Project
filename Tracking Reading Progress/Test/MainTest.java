import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the main menu and user interactions of the Book Tracker.
 */
public class MainTest {

    /**
     * Runs the Main program with simulated user input
     * and captures its console output.
     *
     * @param userInput the input entered by the simulated user
     * @return the output printed by the program
     */
    private String runMainWithInput(String userInput) {

        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;

        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(
                    userInput.getBytes(StandardCharsets.UTF_8)));

            System.setOut(new PrintStream(output));

            Main.main(new String[0]);

            return output.toString(StandardCharsets.UTF_8);

        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }

    /**
     * Tests that selecting option 5 displays the exit message.
     */
    @Test
    public void testExitMessage() {
        String result = runMainWithInput("5\n");

        assertTrue(result.contains("Goodbye!"));
    }

    /**
     * Tests that an invalid menu choice displays an error message.
     */
    @Test
    public void testInvalidMenuChoice() {
        String result = runMainWithInput("9\n5\n");

        assertTrue(result.contains("Invalid choice. Choose from 1 to 5."));
    }
}