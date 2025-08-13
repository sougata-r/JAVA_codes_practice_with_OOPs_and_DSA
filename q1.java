import java.util.*;
class plate{
    int len;
    int width;
    plate(int len,int width){
        this.len=len;
        this.width=width;
        System.out.println("length: "+len+"width: "+width);
    }

}
class box2 extends plate{
    int height;
    box2(int l,int w,int h){
        super(l,w);
        this.height=h;

        System.out.println("length: "+len+"width: "+width+"height: "+height);

    }
}
class wordbox extends box2{
    int thick;
    wordbox(int l,int w,int h,int thick){
        super(l,w,h);
        this.thick=thick;
        System.out.println("length: "+len+"width: "+width+"height: "+height+"thick: "+thick);

    }
}

class q1{
    public static void main(String[] args) {

        System.out.println("Enter all dimensions: ");

        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt();
        int w = sc.nextInt();
        int h=sc.nextInt();
        int t = sc.nextInt();
        wordbox obj = new wordbox(l,w,h,t);

    }
}
