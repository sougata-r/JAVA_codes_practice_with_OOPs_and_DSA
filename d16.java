import java.util.*;
public class d16 {
    public static void main(String[] args) {
        String s1="hello";
        String s2="ehllo";
        String rev=new StringBuilder(s1).reverse().toString();
        System.out.println(rev);
//        for (int i=1;i<=s1.length();i++)
//            String substring=s1.substring(1);
//        System.out.println(substring);
        if(s1.length()==s2.length()){
            char[] a=s1.toCharArray();
            char[] b=s2.toCharArray();
            Arrays.sort(a);
            Arrays.sort(b);
            boolean res=Arrays.equals(a,b);
            if(res)
                System.out.println("equal");
            else
                System.out.println("not equal");
        }
        else
            System.out.println("not equal");
    }
}
