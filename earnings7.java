interface e1{
    final int basic=20000;
    void earnings();
    void deductions();
    void bonus();
}
class f1 implements e1{

    @Override
    public void deductions() {
        int d=500;
        System.out.println(d);
    }

    @Override
    public void bonus() {
        int b=4500;
        System.out.println(b);
    }
    public void earnings() {
        int e=20000+4300+100;
        System.out.println(e);
    }
}

public class earnings7 {
    public static void main(String[] args) {
        e1 o1=new f1();
        o1.earnings();
        o1.deductions();
        o1.bonus();
    }
}
