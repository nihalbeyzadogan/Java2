package Klausuraufgaben.IBAN;

public class FalscheIBANException extends RuntimeException {

    public FalscheIBANException() {
        super("Ungültige IBAN.");
    }

    public FalscheIBANException(String msg) {
        super("Ungültige IBAN: " + msg);
    }
}

