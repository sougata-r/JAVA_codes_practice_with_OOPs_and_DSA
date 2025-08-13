import java.util.Scanner;

public class d12 extends Thread{
    int start;
    int end;
    public void run() {
        Scanner sc=new Scanner(System.in);
        start= sc.nextInt();
        end=sc.nextInt();
        for (int i=start;i<=end;i++){
            System.out.println(i);
            try {
                Thread.sleep(5);
            }
            catch (Exception e){
                System.out.println(e);
            }
        }

    }

    public static void main(String[] args) {

            d12 m=new d12();
            Thread obj=new Thread(m);
            obj.start();
    }
}
