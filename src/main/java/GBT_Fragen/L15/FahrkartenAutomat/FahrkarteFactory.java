package GBT_Fragen.L15.FahrkartenAutomat;

public class FahrkarteFactory {
    public static Fahrkarte create(TicketTyp typ, String fahrziel) {
        return switch (typ) {
            case EINZEL -> new Einzelfahrkarte(fahrziel);
            case TAGES -> new Tageskarte(fahrziel);
        };
    }
}

