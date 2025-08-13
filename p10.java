import java.util.Scanner;

abstract class student2{
    int rollno;
    int regno;

    abstract void course();
    void getinput(){

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter rollnum:");
        rollno=sc.nextInt();
        System.out.println("Enter regnum:");
        regno=sc.nextInt();
    }
}
class kiitan extends student2{

    void course(){
        System.out.println("rollnum:"+rollno+"  registration num: "+regno+"  B.TECH, Computer Science");
    }
}


class p10 {
    public static void main(String[] args) {
        student2 obj=new kiitan();
        obj.getinput();
        obj.course();
    }
}
