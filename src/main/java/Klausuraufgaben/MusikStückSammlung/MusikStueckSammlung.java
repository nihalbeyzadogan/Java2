package Klausuraufgaben.MusikStückSammlung;

import java.util.*;

public class MusikStueckSammlung {
    private Map<String, MusikStueck> sammlung = new HashMap<>();

    public void musikStueckEinfuegen(MusikStueck neu){
        if(sammlung.containsKey(neu.titel)){
            throw new IllegalArgumentException("Titel '" + neu.titel + "' existiert bereits.");
        }
        sammlung.put(neu.titel, neu);
    }

    public List<MusikStueck> getAlleMusikStueckeNachTitel(){
        List<MusikStueck> liste =new ArrayList<>(sammlung.values());
        Collections.sort(liste, new VergleicheMusikStueckTitel());
        return liste;
    }

    public List<MusikStueck> getAlleMusikStueckeNachLaenge(){
        List<MusikStueck> liste = new ArrayList<>(sammlung.values());
        Collections.sort(liste,new VergleicheMusikStueckLaenge());
        return liste;
    }
}
