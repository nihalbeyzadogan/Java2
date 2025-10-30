package Klausuraufgaben.Buchverwaltung;

public class Roman extends Buch{
    private String genre;
    public Roman(String title, String autor, String genre){
        super(title,autor);
        this.genre=genre;
    }

    @Override
    public void zeigeInfo(){
//        super.zeigeInfo();
        System.out.println(" Genre: " + genre );
    }
}
