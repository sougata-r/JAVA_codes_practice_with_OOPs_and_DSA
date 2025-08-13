import java.util.Scanner;

class p2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a,b;
        double c;
        String[] binary={"000","001","010","011","100","101","110","111"};
        a= sc.nextInt();
        b= sc.nextInt();
        c=Math.sqrt(a*a+b*b);
        System.out.println(c);
        System.out.println(a^b);
        System.out.println(b>>1);
        System.out.println(a<<2);
//        System.out.println(binary(a));
//        int arr[]={31,28,31,30,31,30,31,31,30,31,30,31};
//        for(int i=0;i<arr.length;i++){
//            System.out.println("the no of days of month:"+i+"is:"+arr[i]);
//
//        }
    }
}
