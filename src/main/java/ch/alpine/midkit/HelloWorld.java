package ch.alpine.midkit;

import javax.swing.JFrame;
import javax.swing.JSplitPane;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.BorderLayout;

public class HelloWorld {
    public static void main(String[] args) {
        // Create the JFrame
        JFrame frame = new JFrame("Hello World with SplitPane");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        // Create two panels for the split pane
        JPanel panel1 = new JPanel();
        panel1.add(new JButton("Panel 1"));

        JPanel panel2 = new JPanel();
        panel2.add(new JButton("Panel 2"));

        // Create a JSplitPane and add the panels to it
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panel1, panel2);
        splitPane.setResizeWeight(0.5); // Set the initial resize weight

        // Add the split pane to the frame
        frame.add(splitPane, BorderLayout.CENTER);

        // Make the frame visible
        frame.setVisible(true);
    }
}
