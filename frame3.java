import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class frame3 extends Frame implements ActionListener {
    JTextField tf;
    JLabel l;
    JButton b;
    frame3(){
        tf=new JTextField();
        tf.setBounds(50,50,100,100);

        l=new JLabel();
        l.setBounds(100,50,100,100);

        b=new JButton("Find IP");
        b.setBounds(100,200,100,100);

        add(b);
        add(tf);
        add(l);

        setSize(500,500);
        setLayout(null);
        setVisible(true);

    }
    public void actionPerformed(ActionEvent e){
        try{
            String host=tf.getText();
            String ip=java.net.Inet4Address.getByName(host).getHostAddress();
            l.setText("IP of "+host+"is:"+ip);
        }
        catch (Exception i){
            System.out.println(i);
        }

    }

    public static void main(String[] args) {
        new frame3();
    }
}
