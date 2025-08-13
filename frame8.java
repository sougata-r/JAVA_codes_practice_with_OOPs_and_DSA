import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class frame8 {
    public static void main(String[] args) {
        JFrame f=new JFrame("tfh");
        JPasswordField t1=new JPasswordField();
        t1.setBounds(50,50,100,10);
        JPasswordField t2=new JPasswordField();
        t2.setEchoChar('$');
        t2.setBounds(200,50,100,10);
        JLabel lb=new JLabel();
        lb.setBounds(50,5,100,30);
        lb.setToolTipText("this is label");
        JLabel lb1=new JLabel();
        lb1.setBounds(80,15,50,30);
        lb1.setToolTipText("this is differennce");
        JButton b=new JButton("Sum");
        b.setBounds(50,100,70,20);
        b.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int a=Integer.parseInt(t1.getText());
                int b=Integer.parseInt(t2.getText());
                lb.setText("Sum:"+(a+b));

            }
        });
        JButton b1=new JButton("Difference");
        b1.setBounds(130,100,80,30);
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int a=Integer.parseInt(t1.getText());
                int b=Integer.parseInt(t2.getText());
                lb1.setText("Diff:"+(a-b));

            }
        });
        JLabel lb2=new JLabel();
        lb2.setBounds(80,15,50,30);
        lb2.setToolTipText("this is mul");
        JButton b2=new JButton("MUL");
        b2.setBounds(200,100,70,20);

        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int a=Integer.parseInt(t1.getText());
                int b=Integer.parseInt(t2.getText());
                lb2.setText("MUL:"+(a*b));

            }
        });
        f.add(t1);
        f.add(t2);
        f.add(b);
        f.add(b1);
        f.add(lb);
        f.add(lb1);
        f.add(lb2);
        f.add(b2);
        f.setSize(500,500);
        f.setLayout(null);
        f.setVisible(true);
    }
}
