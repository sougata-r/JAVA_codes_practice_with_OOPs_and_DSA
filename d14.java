public class d14 {
    synchronized void t1() {
        System.out.println("i");
        System.out.println("am");
        System.out.println("sougata");
    }
}
    class abc extends Thread{
        static d14 b;
        @Override
        public void run() {
            b.t1();
        }

        public static void main(String[] args) {
            b=new d14();
            abc m1=new abc();
            Thread m=new Thread(m1);
            m.start();
            abc n=new abc();
            n.start();
        }
    }

