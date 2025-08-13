public class d3 extends Thread{
    public static void main(String[] args) {
        Thread t1=new Thread("new thread");
        t1.start();
        System.out.println(t1.getName());
    }
}
