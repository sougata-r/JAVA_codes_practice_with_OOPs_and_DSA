class z5 extends Thread {
    @Override
    public void run() {
        System.out.println("hii");
    }
}
class z6 extends Thread {
    @Override
    public void run() {
        System.out.println("hello");
    }
}
class z7 extends Thread {
    @Override
    public void run() {
        System.out.println("bye");
    }
}
public class d5{
    public static void main(String[] args) {
        z5 t1=new z5();
        z6 t2=new z6();
        z7 t3=new z7();

        System.out.println(t1.getPriority());
        System.out.println(t2.getPriority());
        System.out.println(t3.getPriority());

        t1.setPriority(6);
        t2.setPriority(4);
        t3.setPriority(9);

        t1.start();
        t2.start();
        t3.start();
    }
}
