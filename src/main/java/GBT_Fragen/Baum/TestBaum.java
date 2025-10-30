package GBT_Fragen.Baum;

public class TestBaum {
    public static void main(String[] args){
        Baum<Integer> wurzel = new Baum<>(10);
        wurzel.setLinks(new Baum<>(5));
        wurzel.setRechts(new Baum<>(15));
        wurzel.getLinks().setLinks(new Baum<>(2));
        wurzel.getLinks().setRechts(new Baum<>(7));
        wurzel.getRechts().setRechts(new Baum<>(20));

        System.out.println("Tüm düğümler:");
        wurzel.durchlaufe(n -> System.out.println("Knoten: " + n));

        System.out.println("\nSadece 10'dan büyükler:");
        wurzel.durchlaufe(n -> {
            if (n > 10) System.out.println("Groß: " + n);
        });
    }
}
