import java.util.Scanner;

class hrsException extends Exception{
    hrsException(String s){
    super(s);
}}
class minException extends Exception{
    minException(String s) {
        super(s);
    }
}
class secException extends Exception {
    secException(String s) {
        super(s);
    }
}
class Time {

    void check(){
        Scanner sc=new Scanner(System.in);
        try {
            System.out.println("hours:");
            int h= sc.nextInt();
            System.out.println("min");
            int min= sc.nextInt();
            System.out.println("sec");
            int sec= sc.nextInt();
            if(h>24 || h<0 )
                throw new hrsException("hrsexc");
            if(min>60 || min<0)
                throw new minException("minexc");
            if( sec>60 || sec<0)
                throw new secException("secexc");
//            if((h>24 || h<0) && (min>60 || min<0) && (sec>60 || sec<0)) {
//
//            }
        }

        catch (hrsException h){
            System.out.println(h.getMessage());
            }
        catch (minException m){
            System.out.println(m.getMessage());
        }
        catch (secException s){
            System.out.println(s.getMessage());
        }
    }

}



public class d4 {
    public static void main(String[] args) {

        Time obj = new Time();
        obj.check();
    }
}
