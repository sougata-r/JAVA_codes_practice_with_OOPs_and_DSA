public class d2 extends Thread{
    public void run() {
        System.out.println("hii");
    }

    public static void main(String[] args) {
        d2 obj=new d2();
        obj.start();
    }
}
