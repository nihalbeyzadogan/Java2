package GBT_Fragen.Baum;

@FunctionalInterface
public interface Visitor<T> {
    void besuche(T daten);
}
