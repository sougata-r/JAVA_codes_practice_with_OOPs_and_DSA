import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class endsem14 extends JFrame {
    public static void main(String[] args) {
        JFrame f = new JFrame();
        f.setLayout(new FlowLayout());
        String[] s={"a","b","c","d","e"};
        JComboBox c1=new JComboBox<>(s);
        JLabel l=new JLabel("hello");
        l.setBounds(100,100,250,250);
        c1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                l.setForeground(Color.BLUE);
                l.setBackground(Color.BLACK);

            }
        });

        f.add(c1);
        f.add(l);
        f.setSize(500, 500);
        f.setVisible(true);
    }
}