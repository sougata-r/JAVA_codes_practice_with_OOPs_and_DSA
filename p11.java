interface motor{
    int capacity=50;
    void run();
    void consume();
}
class Washing_machine implements motor{
    public void run(){
        System.out.println("Run time: 12 hrs cont");
    }
    public void consume(){
        System.out.println("per hour consumes: 10 units of electricity");
        System.out.println("capacity of motor is:"+capacity);
    }

}

class p11 {
    public static void main(String[] args) {
        motor obj=new Washing_machine();
        obj.consume();
    }
}
