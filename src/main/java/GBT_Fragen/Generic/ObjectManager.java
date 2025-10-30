package GBT_Fragen.Generic;

import java.util.ArrayList;
import java.util.List;

public class ObjectManager<T> {
    List<T> list;

    public ObjectManager(){
        list = new ArrayList<>();
    }

    public void add(T obj){
        list.add(obj);
    }

    public List<T> getAll() {
        return list;
    }
}
