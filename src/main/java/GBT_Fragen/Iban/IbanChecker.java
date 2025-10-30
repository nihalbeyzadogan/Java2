package GBT_Fragen.Iban;

public class IbanChecker {
    String iban;

    public IbanChecker(String iban)throws FalscheIBANException{
        String a = "DE";
        boolean check =false;
            if(a.charAt(0) == iban.charAt(0) && a.charAt(1) == iban.charAt(1)){
                check = true;
            }else{
                check = false;
            }

        if(check && iban.length() == 22){
            System.out.println("IBAN korrekt");
        }else{
            throw new FalscheIBANException("Iban muss mit DE anfangen");
        }
    }
}
