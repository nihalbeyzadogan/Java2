package GBT_Fragen.L14;

public class AlterChecker {
    public static void pruefe(int alter) throws IllegalArgumentException {
        if (alter < 0 || alter > 120)
            throw new IllegalArgumentException("Alter ungueltig");
    }

    public static void main(String[] args){
        pruefe(25);
    }
}

