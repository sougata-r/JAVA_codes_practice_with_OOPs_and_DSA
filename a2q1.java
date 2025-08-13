import java.util.Scanner;
class s1{
    boolean checkprime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0)
                return false;
        }
                return true;

    }
}

class a2q1 {
    public static void main(String[] args) {
        int[] a=new int[5];
        System.out.println("enter first 3 num:");
        for(int i=0;i< args.length;i++) {
            a[i]=Integer.parseInt(args[i]);
           //System.out.println(args[i]);
        }
            Scanner sc = new Scanner(System.in);
            System.out.println("enter next 2 num:");
            for (int i = 3; i < 5; i++)
                a[i] = sc.nextInt();

        s1 obj=new s1();
        int primecount=0;
        int c1=0;
        for (int n:a) {
            if (obj.checkprime(n))
                primecount++;
        }
        System.out.println(primecount);
    }
}
