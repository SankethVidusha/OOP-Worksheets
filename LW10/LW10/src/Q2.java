import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Q2 extends JFrame {
    public Q2() {
        setTitle("Menu Example");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create JMenuBar [cite: 17]
        JMenuBar menuBar = new JMenuBar();

        // Create File Menu [cite: 18]
        JMenu fileMenu = new JMenu("File");

        // Create Menu Items [cite: 19]
        JMenuItem openItem = new JMenuItem("Open");
        JMenuItem exitItem = new JMenuItem("Exit");

        // Disable "Open" [cite: 21]
        openItem.setEnabled(false);

        // Add ActionListener to Exit [cite: 20]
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
    }

    public static void main(String[] args) {
        new Q2().setVisible(true);
    }
}