import java.io.PrintWriter;

public class chexc {
    public static void main(String[] args) {
        PrintWriter pw;
        try {
            pw=new PrintWriter("jui.txt");
            pw.println("saved");
        }
        catch (Exception e){
            System.out.println(e);
        }
    }
}
