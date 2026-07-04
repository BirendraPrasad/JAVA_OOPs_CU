package AWT;

import java.awt.*;
import java.awt.event.*;

public class SimpleAWTWindow {
    public static void main(String[] args) {
        // Create a Frame
        Frame frame = new Frame("Hello Java folks _ it's a AWT Example ");
        frame.setSize(400, 200);
        frame.setLayout(new FlowLayout());

        // Create Components
        Label label = new Label("Enter your name: ");
        TextField textField = new TextField(20);
        Button button = new Button("Submit");
        Label resultLabel = new Label();

        // Add Event Listener
        button.addActionListener(e -> {
            String name = textField.getText();
            resultLabel.setText("Hello, " + name + "!");
        });

// Add Components to Frame
        frame.add(label);
        frame.add(textField);
        frame.add(button);
        frame.add(resultLabel);

        // Window closing logic (standard for AWT)
        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        frame.setVisible(true);
    }
}