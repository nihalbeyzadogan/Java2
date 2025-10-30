package Klausuraufgaben.IBAN;

public class IbanValidator {

    public static void checkIban(String iban){
        if(iban == null || iban.length() != 22){
            throw new FalscheIBANException("Länge der IBAN ist ungültig: " + iban);
        }
        if(!iban.startsWith("DE")){
            throw new FalscheIBANException("IBAN beginnt nicht mit 'DE': " + iban);
        }

        String rest = iban.substring(2);
        if(!rest.matches("[A-Z0-9] {20}")){
            throw new FalscheIBANException("Kontoteil enthält ungültige Zeichen: " + iban);
        }
    }
}
