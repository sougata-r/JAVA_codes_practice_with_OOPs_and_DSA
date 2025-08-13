import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class frame4 {
    public static void main(String[] args) {
        JFrame f=new JFrame();
        JLabel lb=new JLabel();
        lb.setBounds(50,5,100,30);
        lb.setToolTipText("this is label");
        JButton b=new JButton("click here");
        b.setBounds(50,100,100,100);
        b.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lb.setText("Welcome");
            }
        });
        f.add(b);
        f.add(lb);
        f.setSize(300,300);
        f.setLayout(null);
        f.setVisible(true);
    }
}
