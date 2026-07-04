package Swing;

import javax.swing.*;
public class table {
    public static void main(String[] args) {
        JFrame frame = new JFrame("JTable Example");
        String[] columns = {"ID", "Name", "Marks"};
        String[][] data = {
                {"1", "Amar", "87"},
                {"2", "Bhoomika", "92"},
                {"3", "Swapna", "78"},
                {"4", "Suresh", "87"}
        };
        JTable table = new JTable(data, columns);
        JScrollPane scrollPane = new JScrollPane(table);
        frame.add(scrollPane);
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
