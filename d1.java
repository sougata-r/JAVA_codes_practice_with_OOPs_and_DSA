class d1 implements Runnable{
    public void run(){
        System.out.println("hello");
    }

    public static void main(String[] args) {
        d1 obj=new d1();
        Thread t1=new Thread(obj);
        t1.start();
    }
}
