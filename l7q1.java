import java.util.Scanner;

public class l7q1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s= sc.next();
        if(s==s.toUpperCase())
            s=s.toLowerCase();
        else
            s=s.toUpperCase();
        System.out.println(s);
        char[] a=s.toCharArray();
        for (int i=a.length-1;i>=0;i--)
            System.out.print(a[i]);
        System.out.println();
        String s2=sc.next();
        System.out.println(s.compareTo(s2));
        String m=s.concat(s2);
        System.out.println(m);
        System.out.println(s2.toUpperCase());
        System.out.println(m.toLowerCase());
        System.out.println(s.indexOf('s'));
        char[] b=m.toCharArray();
        for(int i=0;i<b.length-1;i++)
        {
            for (int j=b.length-1;j>=0;j--)
            {
                if(b[i]==b[j])
                    System.out.println("palindrome");
                else
                    System.out.println("not palindrome");
            }
        }

        System.out.println("wordcount: "+b.length);
    }
}
