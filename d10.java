public class d10 extends Thread{
    @Override
    public void run() {
        for (int i=1;i<=5;i++)
            System.out.println("run: "+Thread.currentThread().getName());
        this.m1();
    }
    public void m1(){

        System.out.println("m1: "+Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        System.out.println(Thread.currentThread());
        d10 obj=new d10();
//        obj.run();
//        obj.m1();
        Thread t1=new Thread(obj);
        t1.setName("thread 1");
        t1.start();
        Thread t2=new Thread(obj);
        t2.setName("thread 2");
        t2.start();
    }
}
