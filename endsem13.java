import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class endsem13 extends JFrame {
    public static void main(String[] args) {
        JFrame f = new JFrame();
        String[] c={"Red","Blue","Green","Yellow","Brown"};
        JList<String> colour=new JList<>(c);
        colour.setBounds(50,50,100,100);
        colour.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                colour.setBackground(Color.orange);
            }
        });
        f.setSize(500,500);
        f.add(colour);
        f.setLayout(null);
        f.setVisible(true);
    }
}
