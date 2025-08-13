import java.util.*;
class l6q3
{
    public void processinput(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int a=sc.nextInt();
        if(a<0)
            System.out.println(2*a);
        else
            throw new ArithmeticException("caught the exception");

    }

    public static void main(String[] args)
    {
        l6q3 obj=new l6q3();
        obj.processinput();

    }
}