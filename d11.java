public class d11 extends Thread{
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().isAlive());
    }

    public static void main(String[] args) throws Exception{
        d11 obj=new d11();
        Thread t=new Thread(obj);
        Thread t2=new Thread(obj);
        t.join(1000);

        System.out.println("joining after 1000 ms");
        t.start();
        t2.start();
        System.out.println(Thread.currentThread().getName());

    }
}
