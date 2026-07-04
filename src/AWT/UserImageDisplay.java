//package AWT;
//
//import java.awt.*;
//import java.awt.event.*;
//
//public class UserImageDisplay extends Frame implements ActionListener {
//
//    Label l1, l2, l3;
//    TextField t1, t2;
//    Button b1;
//
//    String name;
//    Image img;
//
//    UserImageDisplay() {
//
//        // Frame title
//        setTitle("User Name and Image Display");
//
//        // Layout
//        setLayout(null);
//
//        // Name Label
//        l1 = new Label("Enter Name:");
//        l1.setBounds(50, 50, 100, 30);
//
//        // Name TextField
//        t1 = new TextField();
//        t1.setBounds(170, 50, 200, 30);
//
//        // Image Path Label
//        l2 = new Label("Enter Image Path:");
//        l2.setBounds(50, 100, 120, 30);
//
//        // Image Path TextField
//        t2 = new TextField();
//        t2.setBounds(170, 100, 200, 30);
//
//        // Button
//        b1 = new Button("Display");
//        b1.setBounds(150, 160, 100, 40);
//
//        // Output Label
//        l3 = new Label("");
//        l3.setBounds(100, 220, 300, 30);
//
//        // Add Action Listener
//        b1.addActionListener(this);
//
//        // Add Components
//        add(l1);
//        add(t1);
//
//        add(l2);
//        add(t2);
//
//        add(b1);
//        add(l3);
//
//        // Frame size
//        setSize(500, 500);
//
//        // Show frame
//        setVisible(true);
//
//        // Close window
//        addWindowListener(new WindowAdapter() {
//            public void windowClosing(WindowEvent we) {
//                System.exit(0);
//            }
//        });
//    }
//
//    // Button Click Event
//    public void actionPerformed(ActionEvent e) {
//
//        // Get user name
//        name = t1.getText();
//
//        // Get image path
//        String imagePath = t2.getText();
//
//        // Load image
//        img = Toolkit.getDefaultToolkit().getImage(imagePath);
//
//        // Display name
//        l3.setText("Welcome " + name);
//
//        // Repaint frame
//        repaint();
//    }
//
//    // Paint method to draw image
//    public void paint(Graphics g) {
//
//        if (img != null) {
//
//            g.drawImage(img, 150, 260, 260, 250, this);
//        }
//    }
//
//    public static void main(String args[]) {
//
//        new UserImageDisplay();
//    }
//}



package AWT;

import java.awt.*;
import java.awt.event.*;
import javax.swing.ImageIcon;

public class UserImageDisplay extends Frame implements ActionListener {

    Label l1, l2, l3;
    TextField t1, t2;
    Button b1;

    String name;
    Image img;

    UserImageDisplay() {

        setTitle("User Name and Image Display");
        setLayout(null);

        l1 = new Label("Enter Name:");
        l1.setBounds(50, 50, 100, 30);

        t1 = new TextField();
        t1.setBounds(170, 50, 200, 30);

        l2 = new Label("Enter Image Path:");
        l2.setBounds(50, 100, 120, 30);

        t2 = new TextField();
        t2.setBounds(170, 100, 250, 30);

        b1 = new Button("Display");
        b1.setBounds(170, 150, 100, 40);

        l3 = new Label("");
        l3.setBounds(100, 210, 300, 30);

        b1.addActionListener(this);

        add(l1);
        add(t1);
        add(l2);
        add(t2);
        add(b1);
        add(l3);

        setSize(600, 550);
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }

    public void actionPerformed(ActionEvent e) {

        name = t1.getText();
        String imagePath = t2.getText();

        // Load image properly
        ImageIcon icon = new ImageIcon(imagePath);

        if (icon.getIconWidth() > 0) {
            img = icon.getImage();
            l3.setText("Welcome " + name);
        } else {
            img = null;
            l3.setText("Image not found!");
        }

        repaint();
    }

    public void paint(Graphics g) {

        if (img != null) {
            g.drawImage(img, 150, 260, 250, 200, this);
        }
    }

    public static void main(String args[]) {
        new UserImageDisplay();
    }
}