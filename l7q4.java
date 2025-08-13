
import java.io.*;
public class l7q4 {
    public static void main(String[] args) {
        try {
            FileInputStream fin=new FileInputStream("abc.txt");
            FileInputStream f2=new FileInputStream("jui.txt");
            FileOutputStream fout=new FileOutputStream("xyz.txt");
            int b1,b2;
            boolean flag=true;
            while ((b1 = fin.read()) != -1 && (b2 = f2.read()) != -1) {
                if(b1!=b2) {
                    flag = false;
                    break;
                }
            }
            if(fin.read()!=-1 && f2.read()!=-1)
                flag=false;
            if(flag)
                System.out.println("identical");
            else
                System.out.println("not identical");
            fin.close();
           // fout.close();
        }
        catch(FileNotFoundException e){
            System.out.println(e.getMessage());
        }
        catch (IOException i){
            System.out.println(i.getMessage());
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }

    }
}
