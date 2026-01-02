

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Q4 extends JFrame { // Class naming format

    public Q4() {
        // 1. Setup JFrame
        setTitle("Student Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout()); // Use BorderLayout for positioning


        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem openItem = new JMenuItem("Open");
        JMenuItem exitItem = new JMenuItem("Exit");

        openItem.setEnabled(false); // Disable "Open" item
        // Action listener for Exit [cite: 20]
        exitItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        fileMenu.add(openItem);
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);

        // 3. Create JTable with Student Data
        String[] columns = {"Name", "ID", "Marks"};
        String[][] data = {
                {"Amal", "CS/2022/020", "85"},
        {"Nimali", "ET/2022/014", "77"},
        {"Kamal", "CT/2022/011", "92"}
        };

        // Make JTable non-editable
        DefaultTableModel model = new DefaultTableModel(data, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        // Add table to center [cite: 14, 27]
        add(scrollPane, BorderLayout.CENTER);

        // 4. Create JPanel with Buttons [cite: 22, 28]
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(Color.LIGHT_GRAY); // Change background color [cite: 23]

        JButton btnSave = new JButton("Save");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");

        buttonPanel.add(btnSave);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);

        // Add panel to bottom (South) [cite: 28]
        add(buttonPanel, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        // Run the GUI
        SwingUtilities.invokeLater(() -> {
            new Q4().setVisible(true);
        });
    }
}