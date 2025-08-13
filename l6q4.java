import java.util.Scanner;

class time extends Exception{
    int hr;
    int min;
    int sec;
    Scanner sc=new Scanner(System.in);
    void input(){
        System.out.println("Enter hours:");
        hr=sc.nextInt();
        System.out.println("Enter min:");
        min= sc.nextInt();
        System.out.println("Enter sec:");
        sec=sc.nextInt();
//        if(hr<0 && hr>24 || min<0 && min>60 || sec<0 && sec>60)
//            throw new ArithmeticException();
//        else
//            System.out.println(hr+" "+min+" "+sec);
//

    }
}
class l6q4{
    public static void main(String[] args) {
        time obj=new time();
        //obj.input();
        try{
            //obj.input();
            if(obj.hr<0 && obj.hr>24 || obj.min<0 && obj.min>60 || obj.sec<0 && obj.sec>60)
                throw new time();
        }
        catch (time e){
            System.out.println("caught");
            System.out.println(e.getMessage());
        }
    }

}
