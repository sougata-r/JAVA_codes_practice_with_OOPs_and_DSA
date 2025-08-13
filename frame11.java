import javax.swing.*;

public class frame11 {

    frame11(){
        JFrame f=new JFrame();
        JRadioButton r1=new JRadioButton("home");
        r1.setBounds(50,50,50,50);
        JRadioButton r2=new JRadioButton("college");
        r2.setBounds(50,20,50,50);
        ButtonGroup bg=new ButtonGroup();
        bg.add(r1);
        bg.add(r2);
        f.add(r1);
        f.add(r2);
        f.setSize(300,300);
        f.setLayout(null);
        f.setVisible(true);
    }

    public static void main(String[] args) {
        frame11 obj=new frame11();
    }
}
