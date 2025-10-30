package GBT_Fragen.Baum;

public class Baum<E> {
    private E daten;
    private Baum<E> links;
    private Baum<E> rechts;

    public Baum(E daten) {
        this.daten = daten;
    }

    public void setLinks(Baum<E> links) {
        this.links = links;
    }

    public void setRechts(Baum<E> rechts) {
        this.rechts = rechts;
    }

    public E getDaten() {
        return daten;
    }

    public Baum<E> getLinks() {
        return links;
    }

    public Baum<E> getRechts() {
        return rechts;
    }

    public void durchlaufe(Visitor<E> v) {
        if (links != null) {
            links.durchlaufe(v);
        }

        v.besuche(daten); // şu anki düğüm

        if (rechts != null) {
            rechts.durchlaufe(v);
        }
    }
}
