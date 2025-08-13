import java.util.Scanner;
class box{
    int l,w,h;
    Scanner sc=new Scanner(System.in);
    void volume(){
        int l=sc.nextInt();
        int w=sc.nextInt();
        int h=sc.nextInt();
        int vol=l*w*h;
        System.out.println(vol);
    }
}
public class endsem2 {
    public static void main(String[] args) {
//        int[] a={1,3,1,4,6,3,1,4};
//        int c=0;
//        for (int i=0;i<a.length;i++){
//            for (int j=i+1;j<a.length-1;j++){
//                if(a[i]==a[j])
//                    c++;
//                System.out.println(a[i]+":"+c);
//            }
//        }
//        int[][] a=new int[3][3];
//        Scanner sc=new Scanner(System.in);
//        for (int i=0;i<3;i++){
//            for (int j=0;j<3;j++){
//                a[i][j]=sc.nextInt();
//
//            }
//
//        }
//        int d1=0,d2=0;
//        for (int i=0;i<3;i++){
//            for (int j=0;j<3;j++) {
//            if(i==j)
//                d1+=a[i][j];
//            if(i+j==2)
//                d2+=a[i][j];
//
//            }
//
//            }
//        System.out.println(d1);
//        System.out.println(d2);
        box o1=new box();
        o1.volume();

    }
}
