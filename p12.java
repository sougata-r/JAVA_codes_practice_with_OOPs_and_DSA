import java.util.Scanner;

interface employee{
    public abstract void earnings();
     void deductions();
     void bonus();
}
class manager implements employee{
    double basic;
    void input(){

        System.out.println("Enter basic salary:");
        Scanner sc=new Scanner(System.in);
        basic=sc.nextDouble();
    }

     public void earnings() {
        input();
        double da=(0.8*basic);
        double hra=(0.15*basic);
        double total=basic+da+hra;
        System.out.println("the total earnings:"+total);
    }

    public void deductions() {
        double pf=(0.12*basic);
        System.out.println("the deductions are:"+pf);
    }
    public void bonus(){}
}
class substaff extends manager{

    public void bonus() {

        double b=(0.5*basic);
        System.out.println("the total bonus is:"+b);
    }
}

class p12 {
    public static void main(String[] args) {
        employee obj=new substaff();
        obj.earnings();
        obj.deductions();
        obj.bonus();
    }
}
