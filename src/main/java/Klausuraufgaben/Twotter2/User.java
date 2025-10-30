package Klausuraufgaben.Twotter2;

import java.io.Serializable;

public class User implements Serializable {
    private final String benutzername;
    private String password;

    public User(String benutzername, String password){
        this.benutzername=benutzername;
        this.password=password;
    }

    public String getName(){
        return benutzername;
    }
    public String getPassword(){
        return password;
    }
    public void setPassword(String p){
        this.password=p;
    }
    @Override
    public String toString(){
        return benutzername;
    }
}
