import java.util.Scanner;

public class endsem1 {
    public static void main(String[] args) {
//        System.out.println("enter marks:");
//        Scanner sc=new Scanner(System.in);
//        int marks=sc.nextInt();
//        if(marks>=0 && marks<=100){
//            if(marks>=90)
//                System.out.println("O");
//            if(marks>=80 && marks<90)
//                System.out.println("E");
//            if(marks>=70 && marks<80)
//                System.out.println("A");
//            if(marks>=60 && marks<70)
//                System.out.println("B");
//            if(marks>=50 && marks<60)
//                System.out.println("C");
//            if(marks>=40 && marks<50)
//                System.out.println("D");
//        }
//        else
//            System.out.println("Invalid marks");
//       int[] a=new int[3];
//
//       a[0]=Integer.parseInt(args[0]);
//       a[1]=Integer.parseInt(args[1]);
//       a[2]=Integer.parseInt(args[2]);
//        if(a[0]>a[1] && a[1]>a[2])
//            System.out.println(a[0]);
//        if(a[1]>a[0] && a[0]>a[2])
//            System.out.println(a[1]);
//        else
//            System.out.println(a[2]);
    int[] a=new int[5];
    Scanner sc=new Scanner(System.in);
    for (int i=0;i<a.length-1;i++)
        a[i]=sc.nextInt();
    for (int i=0;i<a.length-1;i++){
        for (int j=0;j<a.length-i-1;j++)
        if (a[j]>a[j+1]) {
            int temp = a[j];
            a[j]=a[j+1];
            a[j+1]=temp;
        }
    }
    for (int i=0;i<a.length;i++)
        System.out.println(a[i]);

    }
}
