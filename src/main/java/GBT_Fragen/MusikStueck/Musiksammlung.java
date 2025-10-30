package GBT_Fragen.MusikStueck;

import java.util.ArrayList;
import java.util.List;

public class Musiksammlung {
    private List<MusikStueck> list;

    public Musiksammlung() {
        list = new ArrayList<>();
    }

    public void hinzufuegen(MusikStueck m) {
        list.add(m);
    }

    public List<MusikStueck> gibAlle() {
        return list;
    }

    public MusikStueck findeTitel(String titel) {
        for (MusikStueck m : list) {
            if (m.getTitel().equals(titel)) {
                return m;
            }
        }
        return null;
    }

    public void entferneNachInterpret(String interpret) {
        list.removeIf(m -> m.getInterpret().equals(interpret));
    }
}
