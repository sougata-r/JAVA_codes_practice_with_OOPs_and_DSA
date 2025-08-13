import java.util.Scanner;

interface Employee{
    void getinput();
}
interface Manager extends Employee{
    void getdeptdetails();

}
class Head implements Manager{
            double a;
            String n;
            int b;
            String n2;
    Scanner sc=new Scanner(System.in);
        public void getinput(){
            //double a;String n;
            System.out.println("Enter emp_id:");
            a=sc.nextDouble();
            sc.nextLine();
            System.out.println("Enter emp_name:");
            n=sc.nextLine();
           // System.out.println("emp_id:"+a+" emp_name:"+n);
        }
       public void getdeptdetails(){
          // int b;String n2;
           System.out.println("Enter dept_id:");
           b=sc.nextInt();
           sc.nextLine();
           System.out.println("Enter dep_name:");
           n2=sc.nextLine();
          // System.out.println("dep_id:"+b+" dep_name:"+n2);

        }
        public void print(){
            getinput();
            getdeptdetails();
            System.out.println("emp_id:"+a+" emp_name:"+n);
            System.out.println("dep_id:"+b+" dep_name:"+n2);

        }
}


class p13 {
    public static void main(String[] args) {
//        Employee obj=new Head();
//        obj.getinput();
//        Manager obj2=new Head();
//        obj2.getdeptdetails();

        Head obj3=new Head();
        obj3.print();
    }
}
