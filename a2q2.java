import java.util.Scanner;

abstract class shape{
    abstract double getarea();
    abstract double getperimeter();

    void printinfo(){
        System.out.println(getarea());
        System.out.println(getperimeter());

    }
}
class circle extends shape{
     int r;
    Scanner sc=new Scanner(System.in);
    void input(){
        System.out.println("enter radius:");
        r=sc.nextInt();
    }

    double getarea(){
        input();
        return 3.14*r*r;

    }
    double getperimeter(){
        return 2*3.14*r;

    }
}
class rectangle extends shape{
    int l;
    int b;
    Scanner sc2=new Scanner(System.in);
    void input2(){
        System.out.println("enter length:");
        l=sc2.nextInt();
        System.out.println("enter breadth:");
        b=sc2.nextInt();
    }
    double getarea(){
        input2();
        return 2*(l+b);
    }
    double getperimeter(){
        return l*b;
    }
}



public class a2q2 {
    public static void main(String[] args) {
        circle obj1=new circle();
        rectangle obj2=new rectangle();
        obj1.printinfo();
        obj2.printinfo();
    }

}
