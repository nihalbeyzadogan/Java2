package GBT_Fragen.MusikStueck;

import java.util.Objects;

public class MusikStueck implements Comparable<MusikStueck> {
    private String titel;
    private String interpret;
    private int dauer;

    public MusikStueck(String titel, String interpret, int dauer) {
        this.titel = titel;
        this.interpret = interpret;
        this.dauer = dauer;
    }

    public String getTitel() { return titel; }
    public String getInterpret() { return interpret; }
    public int getDauer() { return dauer; }

    public void setTitel(String titel) { this.titel = titel; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MusikStueck)) return false;
        MusikStueck that = (MusikStueck) o;
        return dauer == that.dauer &&
                titel.equals(that.titel) &&
                interpret.equals(that.interpret);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titel, interpret, dauer);
    }

    @Override
    public String toString() {
        return titel + " von " + interpret + " (" + dauer + "s)";
    }

    @Override
    public int compareTo(MusikStueck other){
        return Integer.compare(this.dauer, other.dauer);
    }

}
