package Klausuraufgaben;

public class StringFormatter {

    String text;

    public StringFormatter(String text){
        this.text=text;
    }

    public StringFormatter toUpper(){
        text = text.toUpperCase();
        return this;
    }
    public StringFormatter trim(){
        text = text.trim();
        return this;
    }

    public StringFormatter replace(String alt, String neu){
        text = text.replace(alt, neu);
        return this;
    }
    public String get(){
        return this.text;
    }

    public static void main(String[] args) {
//         String res = new StringFormatter("  hello world  ")
//                 .trim()
//                 .replace("hello" , "hallo")
//                 .toUpper()
//                 .get();


        String t = " hello world ";
        StringFormatter te = new StringFormatter(t);
        String res = te
                .trim()
                .replace("hello" , "hallo")
                .toUpper()
                .get();
        System.out.println(res);
    }
}
