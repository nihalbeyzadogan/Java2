package GBT_Fragen.USer;

import java.io.Serializable;

public class User implements Serializable {
    private String name;
    private int alter;

    public User(String name, int alter){
        this.name=name;
        this.alter=alter;
    }

    @Override
    public String toString(){
        return name + ", Alter: " + alter;
    }
}
