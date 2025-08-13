import java.util.Scanner;

class Two{
    Scanner sc=new Scanner(System.in);
    int l;
    int b;
    void area(){
        l=sc.nextInt();
        b=sc.nextInt();
        System.out.println(l*b*40);
    }
}
class Three extends Two{
    int h,l,b;
    void area(){
        super.area();
        h=sc.nextInt();
        System.out.println(l*b*h*60);
    }
}

public class endsem5 {
    public static void main(String[] args) {
        Two obj1=new Two();
        obj1.area();
        Three o2=new Three();
        o2.area();
    }
}
