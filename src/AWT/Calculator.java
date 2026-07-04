package AWT;

import java.awt.*;
        import java.awt.event.*;

public class Calculator extends Frame implements ActionListener {

    TextField t1, t2, t3;
    Button b;

    Calculator() {

        setTitle("Calculator");

        t1 = new TextField(10);
        t2 = new TextField(10);
        t3 = new TextField(10);

        b = new Button("Add");

        add(new Label("First Number"));
        add(t1);

        add(new Label("Second Number"));
        add(t2);

        add(b);
        add(t3);

        setLayout(new FlowLayout());

        b.addActionListener(this);

        setSize(300, 200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        int a = Integer.parseInt(t1.getText());
        int b = Integer.parseInt(t2.getText());

        int c = a + b;

        t3.setText(String.valueOf(c));
    }

    public static void main(String args[]) {
        new Calculator();
    }
}