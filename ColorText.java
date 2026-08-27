//Write a Java program to display the text "All The Best" in different colors using JLabel and JFrame classes.

import java.awt.*;
import javax.swing.*;
public class ColorText extends JFrame {
    public ColorText() {
        setTitle("All The Best");
        setSize(400, 300);
        setLayout(new GridLayout(5, 1));
        JLabel l1 = new JLabel("All The Best", JLabel.CENTER);
        l1.setForeground(Color.RED);
        JLabel l2 = new JLabel("All The Best", JLabel.CENTER);
        l2.setForeground(Color.BLUE);
        JLabel l3 = new JLabel("All The Best", JLabel.CENTER);
        l3.setForeground(Color.GREEN);
        JLabel l4 = new JLabel("All The Best", JLabel.CENTER);
        l4.setForeground(Color.MAGENTA);
        JLabel l5 = new JLabel("All The Best", JLabel.CENTER);
        l5.setForeground(Color.ORANGE);
        add(l1);
        add(l2);
        add(l3);
        add(l4);
        add(l5);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    public static void main(String[] args) {
        new ColorText();
    }
}
