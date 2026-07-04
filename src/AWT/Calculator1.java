package AWT;

import java.awt.*;
import java.awt.event.*;

    class Calculator1 extends Frame implements ActionListener {

        TextField t1;
        Button b0,b1,b2,b3,b4,b5,b6,b7,b8,b9;
        Button b_add,b_sub,b_mul,b_div,b_point,b_eql,b_clear,b_close;

        int flag;
        Double num1,num2,result;

        Calculator1() {

            t1 = new TextField();

            b0 = new Button("0");
            b1 = new Button("1");
            b2 = new Button("2");
            b3 = new Button("3");
            b4 = new Button("4");
            b5 = new Button("5");
            b6 = new Button("6");
            b7 = new Button("7");
            b8 = new Button("8");
            b9 = new Button("9");

            b_add = new Button("+");
            b_sub = new Button("-");
            b_mul = new Button("*");
            b_div = new Button("/");
            b_eql = new Button("=");
            b_clear = new Button("C");
            b_close = new Button("Close");

            add(t1);
            add(b0); add(b1); add(b2); add(b3); add(b4);
            add(b5); add(b6); add(b7); add(b8); add(b9);

            add(b_add); add(b_sub);
            add(b_mul); add(b_div);

            add(b_eql);
            add(b_clear);
            add(b_close);

            b_add.addActionListener(this);
            b_sub.addActionListener(this);
            b_mul.addActionListener(this);
            b_div.addActionListener(this);
            b_eql.addActionListener(this);

            setSize(400,400);
            setLayout(new FlowLayout());
            setVisible(true);
        }

        public void actionPerformed(ActionEvent e) {

        }

        public static void main(String args[]) {
            new Calculator1();
        }
    }
