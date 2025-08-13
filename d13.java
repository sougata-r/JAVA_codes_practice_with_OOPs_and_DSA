public class d13 {
    int total = 10;

    synchronized void bs(int seat) {
        if (total >= seat) {
            System.out.println("seat avl");
            total = total - seat;
            System.out.println("left:" + total);
        } else {
            System.out.println("not avl");
            System.out.println("left:" + total);
        }
    }
}
        class syn extends Thread {
            static d13 b;
            int seats;

            @Override
            public void run() {
                b.bs(seats);
            }

            public static void main(String[] args) {
                b=new d13();
                syn sipak=new syn();
                sipak.seats=7;
                sipak.start();
                syn mansi=new syn();
                mansi.seats=8;
                mansi.start();

            }
        }


