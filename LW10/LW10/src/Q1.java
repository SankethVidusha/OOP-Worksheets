import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Q1 extends JFrame {
    public Q1() {
        setTitle("Student Data Table");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Data and Column Names [cite: 10]
        String[][] data = {
                {"Amal", "CS/2022/020", "85"},
                {"Nimali", "ET/2022/014", "77"},
                {"Kamal", "CT/2022/011", "92"}
        };
        String[] columns = {"Name", "ID", "Marks"};

        // Make the table non-editable 
        DefaultTableModel model = new DefaultTableModel(data, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // Create JTable [cite: 12]
        JTable table = new JTable(model);

        // Place in JScrollPane 
        JScrollPane scrollPane = new JScrollPane(table);

        // Add to JFrame using BorderLayout.CENTER 
        add(scrollPane, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        new Q1().setVisible(true);
    }
}