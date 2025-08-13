import java.util.Scanner;

class plate{
    int l;
    int w;
    Scanner sc=new Scanner(System.in);
    plate(int l,int w){
        this.l=l;
        this.w=w;
//        l=sc.nextInt();
//        w=sc.nextInt();
    }
}
class box2 extends plate{
    int h;
    box2(int h,int l,int w){
        super(l,w);
        this.h=h;
//        h=sc.nextInt();
    }
}
class wbox extends box2{
    int t;
    wbox(int l,int w,int h,int t){
        super(h,l,w);
        this.t=t;
//        t=sc.nextInt();
        System.out.println(l+" "+w+" "+h+" "+t);
    }
}
public class endsem6 {
    public static void main(String[] args) {
        plate o1=new wbox(1,2,3,5);
    }

}
