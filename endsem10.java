import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class endsem10 extends JFrame {
    public static void main(String[] args) {
        JFrame f = new JFrame();
        JButton b = new JButton("click");
        b.setBounds(250,250,100,100);
//        JTextArea t1=new JTextArea();
//        t1.setSize(100,100);
//        f.add(t1);
//        JTextField t=new JTextField();
//        t.setBounds(80,80,100,100);
//        f.add(t);
        JLabel l;
        l=new JLabel("Hello how are u");
        l.setBounds(50,50,180,180);
        l.setToolTipText("I am fine");
        b.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                l.setText("I am fine");
            }
        });
        f.add(l);
        f.add(b);
        f.setSize(500,500);
        f.setLayout(null);
        f.setVisible(true);
    }
}
