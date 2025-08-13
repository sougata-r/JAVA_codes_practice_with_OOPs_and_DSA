import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class frame7 {
    public static void main(String[] args) {
        JFrame f=new JFrame("Freame");

        JTextField t1=new JTextField();
        t1.setBounds(50,50,80,20);
        JPasswordField p1=new JPasswordField();
        p1.setBounds(80,50,80,20);
        JLabel lb=new JLabel();
        lb.setToolTipText("Userid and pass");
        lb.setBounds(30,30,100,100);
        JButton b=new JButton("click here");
        b.setBounds(100,100,100,100);
        b.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String a=t1.getText();
                int b=Integer.parseInt(p1.getText());
                lb.setText("Userid:"+String.valueOf(a));
            }
        });
        f.add(t1);
        f.add(b);
        f.add(p1);
        f.add(lb);
        f.setSize(500,500);
        f.setLayout(null);
        f.setVisible(true);

    }
}
