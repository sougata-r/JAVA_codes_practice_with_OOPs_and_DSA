import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class endsem12 extends JFrame {
    public static void main(String[] args) {
        JFrame f = new JFrame();
//       JCheckBox c=new JCheckBox("True");
//       c.setBounds(100,100,70,70);
//        JCheckBox c2=new JCheckBox("False");
//        c2.setBounds(100,200,70,70);
//        f.add(c);
//        f.add(c2);
        JRadioButton r1=new JRadioButton("True");
        r1.setBounds(100,100,70,70);
        JRadioButton r2=new JRadioButton("False");
        r2.setBounds(100,200,70,70);
        ButtonGroup b=new ButtonGroup();
        b.add(r1);
        b.add(r2);
        f.add(r1);
        f.add(r2);
        f.setSize(500,500);
        f.setLayout(null);
        f.setVisible(true);
    }
}
