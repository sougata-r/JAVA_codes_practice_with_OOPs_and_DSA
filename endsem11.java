import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class endsem11 extends JFrame {
    public static void main(String[] args) {
        JFrame f = new JFrame();
        JButton b = new JButton("Sum");
        b.setBounds(450,450,100,100);
        JLabel l;
        l=new JLabel("Icon i");
        l.setBounds(50,50,180,180);
        l.setToolTipText("hi");
        JTextField t1=new JTextField(8);
        t1.setBounds(300,300,100,20);
        JPasswordField t2=new JPasswordField();
        t2.setEchoChar('@');
        t2.setBounds(700,300,100,20);
        b.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
               int a=Integer.parseInt(t1.getText());
               int b2=Integer.parseInt(t2.getText());
               l.setText("Sum:"+String.valueOf(a+b2));
            }
        });
        f.add(t1);
        f.add(t2);
        f.add(l);
        f.add(b);
        f.setSize(1500,1500);
        f.setLayout(null);
        f.setVisible(true);
    }
}
