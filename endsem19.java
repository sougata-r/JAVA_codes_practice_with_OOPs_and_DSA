import java.awt.*;
import java.awt.event.*;

class ColorChangerAWT {
    Frame frame;
    List colorList;
    Button changeColorButton;
    Panel colorPanel;

    ColorChangerAWT() {
        // Frame setup
        frame = new Frame("Color Changer");
        frame.setSize(400, 300);
        frame.setLayout(null);

        // List box with color names
        colorList = new List();
        colorList.add("Red");
        colorList.add("pink");
        colorList.add("Green");
        colorList.add("Blue");
        colorList.add("Yellow");
        colorList.setBounds(50, 50, 100, 100);
        frame.add(colorList);

        // Button
        changeColorButton = new Button("Change Color");
        changeColorButton.setBounds(50, 160, 100, 30);

        // Anonymous inner class for ActionListener
        changeColorButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selectedColor = colorList.getSelectedItem();
                if (selectedColor != null) {
                    switch (selectedColor) {
                        case "Red":
                            colorPanel.setBackground(Color.RED);
                            break;
                        case "Green":
                            colorPanel.setBackground(Color.GREEN);
                            break;
                        case "Blue":
                            colorPanel.setBackground(Color.BLUE);
                            break;
                        case "Yellow":
                            colorPanel.setBackground(Color.YELLOW);
                            break;
                    }
                }
            }
        });

        frame.add(changeColorButton);

        // Panel whose color will change
        colorPanel = new Panel();
        colorPanel.setBounds(200, 50, 150, 140);
        colorPanel.setBackground(Color.RED);
        frame.add(colorPanel);
        frame.setBackground(Color.blue);

        // Window close operation
        frame.setVisible(true);
        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                frame.dispose();
            }
        });
    }

    public static void main(String[] args) {
        new ColorChangerAWT();
    }
}
