

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Q1 extends JFrame implements ActionListener {

    // Components for the Registration Form
    private JLabel title, nameLabel, mobileLabel, genderLabel, dobLabel, addressLabel, resMsg;
    private JTextField tName, tMobile;
    private JRadioButton male, female;
    private ButtonGroup genderGroup;
    private JComboBox<String> day, month, year;
    private JTextArea tAddress, displayArea;
    private JCheckBox terms;
    private JButton submit, reset;

    private String days[] = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31"};
    private String months[] = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "July", "Aug", "Sep", "Oct", "Nov", "Dec"};
    private String years[] = {"1995", "1996", "1997", "1998", "1999", "2000", "2001", "2002", "2003", "2004", "2005"};

    public Q1() {
        setTitle("Registration Form");
        setBounds(300, 90, 800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(null);

        // Title
        title = new JLabel("Registration Form");
        title.setFont(new Font("Arial", Font.PLAIN, 24));
        title.setSize(300, 30);
        title.setLocation(300, 30);
        add(title);

        // Name field
        nameLabel = new JLabel("Name");
        nameLabel.setSize(100, 20);
        nameLabel.setLocation(100, 100);
        add(nameLabel);

        tName = new JTextField();
        tName.setSize(190, 20);
        tName.setLocation(200, 100);
        add(tName);

        // Mobile field
        mobileLabel = new JLabel("Mobile");
        mobileLabel.setSize(100, 20);
        mobileLabel.setLocation(100, 150);
        add(mobileLabel);

        tMobile = new JTextField();
        tMobile.setSize(190, 20);
        tMobile.setLocation(200, 150);
        add(tMobile);

        // Gender selection
        genderLabel = new JLabel("Gender");
        genderLabel.setSize(100, 20);
        genderLabel.setLocation(100, 200);
        add(genderLabel);

        male = new JRadioButton("Male");
        male.setSelected(true);
        male.setSize(75, 20);
        male.setLocation(200, 200);
        add(male);

        female = new JRadioButton("Female");
        female.setSize(80, 20);
        female.setLocation(275, 200);
        add(female);

        genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        // Date of Birth
        dobLabel = new JLabel("DOB");
        dobLabel.setSize(100, 20);
        dobLabel.setLocation(100, 250);
        add(dobLabel);

        day = new JComboBox<>(days);
        day.setSize(50, 20);
        day.setLocation(200, 250);
        add(day);

        month = new JComboBox<>(months);
        month.setSize(60, 20);
        month.setLocation(260, 250);
        add(month);

        year = new JComboBox<>(years);
        year.setSize(60, 20);
        year.setLocation(330, 250);
        add(year);

        // Address
        addressLabel = new JLabel("Address");
        addressLabel.setSize(100, 20);
        addressLabel.setLocation(100, 300);
        add(addressLabel);

        tAddress = new JTextArea();
        tAddress.setSize(200, 75);
        tAddress.setLocation(200, 300);
        tAddress.setLineWrap(true);
        add(tAddress);

        // Terms and Conditions
        terms = new JCheckBox("Accept Terms And Conditions.");
        terms.setSize(250, 20);
        terms.setLocation(150, 400);
        add(terms);

        // Buttons
        submit = new JButton("Submit");
        submit.setSize(100, 20);
        submit.setLocation(150, 450);
        submit.addActionListener(this);
        add(submit);

        reset = new JButton("Reset");
        reset.setSize(100, 20);
        reset.setLocation(270, 450);
        reset.addActionListener(this);
        add(reset);

        // Output area (right side)
        displayArea = new JTextArea();
        displayArea.setSize(300, 400);
        displayArea.setLocation(450, 100);
        displayArea.setLineWrap(true);
        displayArea.setEditable(false);
        add(displayArea);

        // Result message label
        resMsg = new JLabel("");
        resMsg.setSize(500, 25);
        resMsg.setLocation(100, 500);
        add(resMsg);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submit) {
            if (terms.isSelected()) {
                String data1;
                String data = "Name : " + tName.getText() + "\n" + "Mobile : " + tMobile.getText() + "\n";

                if (male.isSelected())
                    data1 = "Gender : Male" + "\n";
                else
                    data1 = "Gender : Female" + "\n";

                String data2 = "DOB : " + (String)day.getSelectedItem() + "/" + (String)month.getSelectedItem() + "/" + (String)year.getSelectedItem() + "\n";
                String data3 = "Address : " + tAddress.getText();

                displayArea.setText(data + data1 + data2 + data3);
                displayArea.setEditable(false);
                resMsg.setText("Registration Successfully..");
            } else {
                displayArea.setText("");
                resMsg.setText("Please accept the terms & conditions..");
            }
        } else if (e.getSource() == reset) {
            String def = "";
            tName.setText(def);
            tAddress.setText(def);
            tMobile.setText(def);
            resMsg.setText(def);
            displayArea.setText(def);
            terms.setSelected(false);
            day.setSelectedIndex(0);
            month.setSelectedIndex(0);
            year.setSelectedIndex(0);
        }
    }

    public static void main(String[] args) {
        new Q1();
    }
}