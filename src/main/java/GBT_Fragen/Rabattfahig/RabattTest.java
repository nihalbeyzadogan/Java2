package GBT_Fragen.Rabattfahig;

import java.util.List;

public class RabattTest {
    public static void main(String[] args) throws Exception{
        List<Rabattfahig> elemente = List.of(
                new Kunde("Ali", true),
                new Kunde("Elif", false),
                new Produkt("Monitor", 120.0),
                new Produkt("USB-Stick", 9.99)
        );
        List<Rabattfahig> mitRabatt = RabattUtil.filter( elemente, x -> x.hatRabatt() );

        for(Rabattfahig r : mitRabatt){
            System.out.println(r.toString() + " hat Rabatt.");
        }

    }
}
