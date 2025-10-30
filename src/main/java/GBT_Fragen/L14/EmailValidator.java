package GBT_Fragen.L14;

public class EmailValidator {
    public static boolean isValid(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }
}
