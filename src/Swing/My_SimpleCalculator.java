package Swing;

import javax.swing.*;
import java.awt.event.*;

public class My_SimpleCalculator extends JFrame implements ActionListener {

    JTextField t1, t2;
    JButton add, multi;
    JLabel result;

    public My_SimpleCalculator() {

        setTitle("My_Simple Calculator");

        t1 = new JTextField();
        t2 = new JTextField();

        add = new JButton("Add");
        multi = new JButton("Multi");

        result = new JLabel("Result : ");

        t1.setBounds(50,50,150,30);
        t2.setBounds(50,100,150,30);

        add.setBounds(50,150,80,30);
        multi.setBounds(140,150,80,30);

        result.setBounds(50,200,200,30);

        add(t1);
        add(t2);
        add(add);
        add(multi);
        add(result);

        add.addActionListener(this);
        multi.addActionListener(this);

        setLayout(null);
        setSize(350,300);
        setVisible(true);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {

        try {

            int a = Integer.parseInt(t1.getText());
            int b = Integer.parseInt(t2.getText());

            if(e.getSource() == add) {
                result.setText("Result : " + (a + b));
            }

            if(e.getSource() == multi) {
                result.setText("Result : " + (a * b));
            }

        } catch(NumberFormatException ex) {

            result.setText("Please enter valid numbers");
        }
    }

    public static void main(String[] args) {

        new My_SimpleCalculator();
    }
}
