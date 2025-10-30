package GBT_Fragen.Rabattfahig;

import java.util.ArrayList;
import java.util.List;

public class RabattUtil {
    public static <T> List<T> filter(List<T> liste, TryPredicate<T> tester) throws Exception{
        List<T> erg = new ArrayList<>();
        for(T element : liste){
            if(tester.test(element)){
                erg.add(element);
            }
        }
        return erg;
    }
}
