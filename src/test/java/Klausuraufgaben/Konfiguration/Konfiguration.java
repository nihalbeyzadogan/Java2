package Klausuraufgaben.Konfiguration;

import Klausuraufgaben.Konfigurator.Konfigurator;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Konfiguration {

    @Test
    public void testParseKonfigToMap() throws IOException {
        Map<String, String> config = Konfigurator.parseKonfigToMap();

        assertEquals("smtp", config.get("mail.transport.protocol"));
        assertEquals("K[O8a}5#", config.get("password"));
    }
}
