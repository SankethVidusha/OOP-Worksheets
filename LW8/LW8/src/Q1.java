//package LW_08;

import javax.swing.*;
import javax.swing.plaf.ColorUIResource;
import java.awt.*;

public class Q1 {
    public static void main(String[] args) {


        //Create the main frame
        JFrame frame = new JFrame("Registration Form");
        frame.setSize(400, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setBackground(Color.green);
        frame.setLayout(null); // Using absolute positioning for the demo layout

        // --- SIGN UP SECTION ---
        JLabel lblSignUp = new JLabel("Sign Up");
        lblSignUp.setFont(new Font("Arial", Font.BOLD, 18));
        lblSignUp.setBounds(150, 10, 100, 30);
        frame.add(lblSignUp);

        // Name Field
        JLabel lblName = new JLabel("Name");
        lblName.setBounds(20, 50, 100, 20);
        frame.add(lblName);
        JTextField txtName = new JTextField("Tony");
        txtName.setBounds(120, 50, 200, 25);
        frame.add(txtName);

        // Email Field (Sign Up)
        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(20, 90, 100, 20);
        frame.add(lblEmail);
        JTextField txtEmail = new JTextField("tony@stark.com");
        txtEmail.setBounds(120, 90, 200, 25);
        frame.add(txtEmail);

        // Gender Field
        JLabel lblGender = new JLabel("Gender");
        lblGender.setBounds(20, 130, 100, 20);
        frame.add(lblGender);
        JRadioButton rbMale = new JRadioButton("Male", true);
        rbMale.setBounds(120, 130, 70, 25);
        JRadioButton rbFemale = new JRadioButton("Female");
        rbFemale.setBounds(190, 130, 80, 25);
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(rbMale);
        genderGroup.add(rbFemale);
        frame.add(rbMale);
        frame.add(rbFemale);

        // Birthday Field
        JLabel lblBirthday = new JLabel("Birthday");
        lblBirthday.setBounds(20, 170, 100, 20);
        frame.add(lblBirthday);

        String[] days = {"1", "2", "3", "4", "5"};
        JComboBox<String> cbDay = new JComboBox<>(days);
        cbDay.setBounds(120, 170, 50, 25);

        String[] months = {"January", "February", "March"};
        JComboBox<String> cbMonth = new JComboBox<>(months);
        cbMonth.setBounds(180, 170, 90, 25);

        String[] years = {"1990", "1991", "1992", "1993"};
        JComboBox<String> cbYear = new JComboBox<>(years);
        cbYear.setBounds(280, 170, 70, 25);

        frame.add(cbDay);
        frame.add(cbMonth);
        frame.add(cbYear);

        // Password Field (Sign Up)
        JLabel lblPass = new JLabel("Password");
        lblPass.setBounds(20, 210, 100, 20);
        frame.add(lblPass);
        JPasswordField txtPass = new JPasswordField();
        txtPass.setBounds(120, 210, 200, 25);
        frame.add(txtPass);

        // Robot Checkbox
        JCheckBox chkRobot = new JCheckBox("I am not a robot."); //[cite: 39, 40]
        chkRobot.setBounds(20, 250, 200, 25);
        frame.add(chkRobot);

        // Sign Up Button
        JButton btnSignUp = new JButton("Sign Up");
        btnSignUp.setBounds(100, 290, 200, 30);
        btnSignUp.setBackground(Color.blue);
        btnSignUp.setForeground(Color.white);
        frame.add(btnSignUp);

        // --- SIGN IN SECTION ---
        JSeparator sep = new JSeparator();
        sep.setBounds(0, 340, 400, 10);
        frame.add(sep);

        JLabel lblSignInHeader = new JLabel("Sign In");
        lblSignInHeader.setFont(new Font("Arial", Font.BOLD, 18));
        lblSignInHeader.setBounds(150, 350, 100, 30);
        frame.add(lblSignInHeader);

        // Email Field (Sign In)
        JLabel lblInEmail = new JLabel("Email");
        lblInEmail.setBounds(20, 390, 100, 20);
        frame.add(lblInEmail);
        JTextField txtInEmail = new JTextField("tony@stark.com");
        txtInEmail.setBounds(120, 390, 200, 25);
        frame.add(txtInEmail);

        // Password Field (Sign In)
        JLabel lblInPass = new JLabel("Password");
        lblInPass.setBounds(20, 430, 100, 20);
        frame.add(lblInPass);
        JPasswordField txtInPass = new JPasswordField();
        txtInPass.setBounds(120, 430, 200, 25);
        frame.add(txtInPass);

        // Sign In Button
        JButton btnSignIn = new JButton("Sign In");
        //btnSignIn.setBounds(20, 470, 100, 30);
        btnSignIn.setBounds(100, 470, 200, 30);
        btnSignIn.setBackground(Color.blue);
        btnSignIn.setForeground(Color.white);
        frame.add(btnSignIn);

        // Set frame visibility
        frame.setVisible(true);
    }
}