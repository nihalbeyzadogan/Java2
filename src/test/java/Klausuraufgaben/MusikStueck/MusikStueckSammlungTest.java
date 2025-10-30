package Klausuraufgaben.MusikStueck;


import Klausuraufgaben.MusikStückSammlung.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MusikStueckSammlungTest {
    @Test
    public void testSortierungNachTitel() {
        MusikStueckSammlung sammlung = new MusikStueckSammlung();
        sammlung.musikStueckEinfuegen(new MusikStueck("Zebra", "Band A", 200));
        sammlung.musikStueckEinfuegen(new MusikStueck("Apfel", "Band B", 180));
        sammlung.musikStueckEinfuegen(new MusikStueck("Mango", "Band C", 240));

        List<MusikStueck> sortiert = sammlung.getAlleMusikStueckeNachTitel();

        assertEquals("Apfel", sortiert.get(0).titel);
        assertEquals("Mango", sortiert.get(1).titel);
        assertEquals("Zebra", sortiert.get(2).titel);
    }

    @Test
    public void testSortierungNachLaenge() {
        MusikStueckSammlung sammlung = new MusikStueckSammlung();
        sammlung.musikStueckEinfuegen(new MusikStueck("Lied1", "Band X", 300));
        sammlung.musikStueckEinfuegen(new MusikStueck("Lied2", "Band Y", 150));
        sammlung.musikStueckEinfuegen(new MusikStueck("Lied3", "Band Z", 200));

        List<MusikStueck> sortiert = sammlung.getAlleMusikStueckeNachLaenge();

        assertEquals(150, sortiert.get(0).laenge);
        assertEquals(200, sortiert.get(1).laenge);
        assertEquals(300, sortiert.get(2).laenge);
    }
}

