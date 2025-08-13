import java.util.Scanner;

class p1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("the num is:"+n);
        System.out.println("the value of n*2:"+n*2);
        int y=20;
        for(int i=0;i<10;i++){
            System.out.println("the n:"+i);
            System.out.println("the output is:"+y);
            y=y-2;
        }
    }
}
