import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class endsem16 {
    public static void main(String[] args) {
        try {
            FileReader fr=new FileReader("xyz.txt");
            BufferedReader br=new BufferedReader(fr);
            StringBuffer b=new StringBuffer();
            int l=0,w=0,c=0,con=0,v=0,d=0;
            String line;
            while ((line=br.readLine())!=null)
                l++;
                b.append(line);
            c=b.length();
            boolean m=false;
            for (int i=0;i<b.length();i++) {
                char cp=b.charAt(i);

                if(Character.isWhitespace(cp))
                    m=false;
                else if (!m) {
                    w++;
                    m=true;

                }
                if(Character.isLetter(cp)){
                    char lower=Character.toLowerCase(cp);
                    if("aeiou".indexOf(lower)!=-1)
                        v++;
                    else
                        con++;
                } else if (Character.isDigit(cp)) {
                    d++;
                }
            }
            System.out.println("line:"+l);
            System.out.println("words:"+w);
            System.out.println("characters:"+c);
            System.out.println("vowels:"+v);
            System.out.println("consonants:"+con);
            System.out.println("digits:"+d);

        }
        catch (FileNotFoundException e){
            System.out.println(e);
        }
        catch (Exception e){
            System.out.println(e);
        }
    }
}
