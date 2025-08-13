import javax.swing.*;
public class frame2 {

    public static void main(String[] args) {
            JFrame f=new JFrame("label");
            JLabel l1,l2;
            l1=new JLabel("First");
            l1.setBounds(50,100,100,30);
            l2=new JLabel("Second");
            l2.setBounds(100,100,100,30);
            f.add(l1);
            f.add(l2);
            f.setSize(300,300);
            f.setLayout(null);
            f.setVisible(true);
    }
}
