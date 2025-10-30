package de.thws.L14;

public class Strecke2 {
    private int a;
    private int b;

    public Strecke2(int a, int b) {
        if(a>b){
            this.a = b;
            this.b = a;
        }else{
            this.a = a;
            this.b = b;
        }
    }
    public boolean uberschneiden(Strecke2 strecke) {
        return !(this.b <= strecke.a || this.a >= strecke.b);
    }
    public String toString() {
        if(a==b){
            return String.valueOf(a);
        }
        else {
            String sb = new String();
            for(int i= 0 ; i< (b - a -1);i++){
                sb += "-";
            }
            return a + sb + b;
        }
    }

    public int getA(){
        return a;
    }
    public int getB(){
        return b;
    }
}
