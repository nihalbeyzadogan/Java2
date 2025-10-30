package GBT_Fragen.Iter;

import java.util.Iterator;

public class ZweiZahlenIterator implements Iterator<Integer> {
    private int count = 0;

    @Override
    public boolean hasNext() {
        return count < 2;
    }

    @Override
    public Integer next() {
        count++;
        if (count == 1) return 7;
        else if (count == 2) return 42;
        else return null;
    }

    @Override
    public void remove() {
        // leer
    }

    public static void main(String[] args) {
        Iterator<Integer> it = new ZweiZahlenIterator();

        while(it.hasNext()) {
            System.out.println("Zahl: " + it.next());
        }
    }
}
