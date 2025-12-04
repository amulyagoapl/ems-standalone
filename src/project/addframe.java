package project;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class addframe extends JFrame {

    private JTextField txtName, txtAge, txtDept;

    public addframe() {
        setTitle("Add Employee");
        setBounds(100, 100, 400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);

        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(50, 40, 100, 25);
        getContentPane().add(lblName);

        txtName = new JTextField();
        txtName.setText("20");
        txtName.setBounds(150, 40, 180, 25);
        getContentPane().add(txtName);

        JLabel lblAge = new JLabel("Age:");
        lblAge.setBounds(50, 80, 100, 25);
        getContentPane().add(lblAge);

        txtAge = new JTextField();
        txtAge.setBounds(150, 80, 180, 25);
        getContentPane().add(txtAge);

        JLabel lblDept = new JLabel("Department:");
        lblDept.setBounds(50, 120, 100, 25);
        getContentPane().add(lblDept);

        txtDept = new JTextField();
        txtDept.setBounds(150, 120, 180, 25);
        getContentPane().add(txtDept);

        JButton btnSave = new JButton("Save");
        btnSave.setBounds(150, 170, 100, 30);
        getContentPane().add(btnSave);

        btnSave.addActionListener(e -> addEmployee());
    }

    private void addEmployee() {
        String name = txtName.getText();
        String ageStr = txtAge.getText();
        String dept = txtDept.getText();

        if (name.isEmpty() || ageStr.isEmpty() || dept.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        try {
            int age = Integer.parseInt(ageStr);
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO employees (name, age, department) VALUES (?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, name);
            pst.setInt(2, age);
            pst.setString(3, dept);
            int rows = pst.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Employee added successfully!");
                txtName.setText("");
                txtAge.setText("");
                txtDept.setText("");
            }

            pst.close();
            con.close();
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Age must be a number.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new addframe().setVisible(true);
    }
}
