import javax.swing.*;
import java.awt.*;

public class frame10 {
    frame10(){
        JFrame f=new JFrame();
        JCheckBox c=new JCheckBox("java");
        c.setBounds(100,100,50,50);
        JCheckBox c2=new JCheckBox("Html");
        c2.setBounds(100,70,50,50);
        CheckboxGroup cg=new CheckboxGroup();

        f.add(c);
        f.add(c2);

        f.setSize(200,200);
        f.setLayout(null);
        f.setVisible(true);
    }
    public static void main(String[] args) {
       frame10 obj= new frame10();
    }
}
