package GBT_Fragen.L16;

public class Etikett implements Druckbar{
    String inhalt;

    public Etikett(String inhalt){
        this.inhalt=inhalt;
    }

    @Override
    public void drucke(){
        System.out.println("Etikett: " + inhalt);
    }
}
