import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class endsem18 extends JFrame {
    public static void main(String[] args) {
        JFrame f=new JFrame("Registration form");
        JButton b=new JButton("Submit");
        b.setBounds(400,400,80,40);
        JLabel l1=new JLabel("Userid");
        l1.setBounds(100,50,100,30);
        JTextField t1=new JTextField();
        t1.setBounds(100,50,160,60);
        JLabel l2=new JLabel("Name");
        l2.setBounds(100,100,100,30);
        JTextField t2=new JTextField();
        t2.setBounds(100,300,100,60);
        JRadioButton r=new JRadioButton("Male");
        JRadioButton r2=new JRadioButton("Female");
        r.setBounds(200,150,70,70);
        r2.setBounds(300,150,70,70);
        ButtonGroup bg=new ButtonGroup();
        bg.add(r);
        bg.add(r2);
        JLabel lb=new JLabel();
        lb.setBounds(100,100,100,100);
        String[] s={"CSE","IT","MECH","CIVIL"};
        JComboBox c=new JComboBox<>(s);
        c.setBounds(300,100,80,80);
        b.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String a=t1.getText();
                String b=t2.getText();
                lb.setText("Submitted"+String.valueOf(a)+b+c);
            }
        });
        f.add(t1);
        f.add(c);
        f.add(t2);
        f.add(b);
        f.add(l1);
        f.add(l2);
        f.add(r);
        f.add(r2);
        f.add(lb);
        f.setSize(500,500);
        f.setLayout(null);
        f.setVisible(true);

    }
}
