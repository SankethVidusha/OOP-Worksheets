import javax.swing.*;
import java.awt.*;

public class Q3 extends JFrame {
    public Q3() {
        setTitle("Button Panel");
        setSize(400, 100);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create JPanel with FlowLayout [cite: 22]
        JPanel panel = new JPanel(new FlowLayout());

        // Change background color [cite: 23]
        panel.setBackground(Color.LIGHT_GRAY);

        // Add buttons [cite: 22]
        JButton btnSave = new JButton("Save");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");

        panel.add(btnSave);
        panel.add(btnUpdate);
        panel.add(btnDelete);

        add(panel);
    }

    public static void main(String[] args) {
        new Q3().setVisible(true);
    }
}