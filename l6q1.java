import java.util.*;
class q1
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        try{
            int a[]=new int[5];

            for (int i=0;i<5;i++)
                a[i]=sc.nextInt();

        }
        catch(Exception e){
            System.out.println(e);

        }

    }
}