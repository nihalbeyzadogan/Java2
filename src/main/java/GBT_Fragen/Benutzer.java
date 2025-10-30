package GBT_Fragen;

import java.util.Objects;

public class Benutzer {
    private String benutzername;
    private String passwort;

    public Benutzer(String benutzername, String passwort) {
        this.benutzername = benutzername;
        this.passwort = passwort;
    }

    public String getName() {
        return benutzername;
    }

    public void setName(String name) {
        this.benutzername = name;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Benutzer)) {
            return false;
        }
        Benutzer b = (Benutzer) o;
        return Objects.equals(benutzername, b.benutzername);
    }

    @Override
    public int hashCode() {
        return Objects.hash(benutzername);
    }
}