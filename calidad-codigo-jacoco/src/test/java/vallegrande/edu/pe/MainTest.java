package vallegrande.edu.pe;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    @Test
    void testConstructorMain() {
        new Main();
    }

    @Test
    void testMainImprimeBienvenidaYSecuencia() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(outputStream));
            Main.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }

        String output = outputStream.toString();

        assertTrue(output.contains("Hello and welcome!"));
        assertTrue(output.contains("i = 1"));
        assertTrue(output.contains("i = 5"));
    }
}
