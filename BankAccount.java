public class BankAccount extends Thread{
    int total=5000;
    synchronized void withdrawl(int amount){
        if(total>400){
            total=total-amount;
            System.out.println("Balance: "+total);
        }
        else {
            System.out.println("insufficient balance and balance is:"+total);
        }

    }
    static BankAccount b;
    int w;
    public void run() {
        b.withdrawl(4000);
    }

    public static void main(String[] args) {
        b=new BankAccount();
        Thread obj1=new Thread();
        //obj1.w=4700;
        obj1.start();
      Thread obj2=new Thread();
       //obj2.w=3500;
       obj2.start();

    }
}
