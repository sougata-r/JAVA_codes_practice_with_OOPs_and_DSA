import java.util.Scanner;

class invrollno extends Exception {
    public invrollno(String s) {
        super(s);
    }
}
class invemail extends Exception{
    public invemail(String s){
    super(s);
}
}

public class d17 {

    public static void main(String[] args) throws invemail,invrollno {
        Scanner sc=new Scanner(System.in);
        try {
            for (int i = 1; i <= 10; i++) {
                System.out.println("enter the details of students:" + i);
                System.out.println("enter name");
                String name = sc.next();
                System.out.println("enter rollno:");
                String r = sc.next();
                System.out.println("enter email:");
                String e = sc.next();
                if (r.length() <7)
                    throw new invrollno("less or more than 10 digits");
                if (!e.equals(r + "@kiit.ac.in"))
                    throw new invemail("invalid email exception");
                else {
                    System.out.println("name:" + name);
                    System.out.println("rollnum:" + r);
                    System.out.println("email:" + e);
                }

            }

        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
