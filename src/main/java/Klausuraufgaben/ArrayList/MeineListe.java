package Klausuraufgaben.ArrayList;

import java.util.*;

public class MeineListe<E> {
    private final List<E> liste;

    public MeineListe(Collection<? extends E> c) {
        this.liste = new ArrayList<>(c);
    }

    public E get(int index) {
        return liste.get(index);
    }

    public int size() {
        return liste.size();
    }

    public boolean add(E e) {
        throw new UnsupportedOperationException("Hinzufügen nicht erlaubt!");
    }

    public void add(int index, E element) {
        throw new UnsupportedOperationException("Hinzufügen nicht erlaubt!");
    }

    public boolean addAll(Collection<? extends E> c) {
        throw new UnsupportedOperationException("Hinzufügen nicht erlaubt!");
    }

    public boolean addAll(int index, Collection<? extends E> c) {
        throw new UnsupportedOperationException("Hinzufügen nicht erlaubt!");
    }


    public static void main(String[] args) {
        MeineListe<String> beyzalist = new MeineListe<>(List.of("a","b"));

        beyzalist.add("v");

    }
}

