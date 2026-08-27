////Write a java program to create a simple GUI using Swing.

import javax.swing.*;

public class SwingExample {
    public static void main(String[] args) {
        JFrame f = new JFrame("Swing Example");

        JButton b = new JButton("Click Me");
        b.setBounds(100, 70, 100, 30);

        f.add(b);
        f.setSize(300, 200);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
