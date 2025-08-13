import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class frame5 {
    public static void main(String[] args) {
        JFrame f=new JFrame();
        JTextField t1=new JTextField("dhf");
        t1.setBounds(50,50,100,10);
        JTextField t2=new JTextField();
        t2.setBounds(100,50,100,10);
        JLabel lb=new JLabel();
        lb.setBounds(50,5,100,30);
        lb.setToolTipText("this is label");
        JButton b=new JButton("Sum");
        b.setBounds(50,100,100,100);
        b.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
               int a=Integer.parseInt(t1.getText());
               int b=Integer.parseInt(t2.getText());
                lb.setText("Sum:"+String.valueOf(a+b));
            }
        });
        f.add(t1);
        f.add(t2);
        f.add(b);
        f.add(lb);
        f.setSize(500,500);
        f.setLayout(null);
        f.setVisible(true);
    }
}
