package GBT_Fragen.MusikStueck;

import java.util.Comparator;

public class VergleicheMusikStueckLaengeAbsteigend implements Comparator<MusikStueck> {
    @Override
    public int compare(MusikStueck m1, MusikStueck m2){
        return Integer.compare(m2.getDauer(), m1.getDauer()); //reverse
    }


}
