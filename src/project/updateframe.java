package project;

import javax.swing.*;

import java.awt.EventQueue;
import java.awt.event.*;
import java.sql.*;

public class updateframe extends JFrame {

    private static final long serialVersionUID = 1L;
    private JTextField txtName, txtAge, txtDept;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                updateframe frame = new updateframe();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public updateframe() {
        setTitle("Update Employee");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        setLocationRelativeTo(null); // center the frame
        getContentPane().setLayout(null);

        JLabel lblName = new JLabel("Employee Name:");
        lblName.setBounds(50, 40, 120, 25);
        getContentPane().add(lblName);

        txtName = new JTextField();
        txtName.setBounds(180, 40, 180, 25);
        getContentPane().add(txtName);

        JLabel lblAge = new JLabel("New Age:");
        lblAge.setBounds(50, 80, 120, 25);
        getContentPane().add(lblAge);

        txtAge = new JTextField();
        txtAge.setBounds(180, 80, 180, 25);
        getContentPane().add(txtAge);

        JLabel lblDept = new JLabel("New Department:");
        lblDept.setBounds(50, 120, 120, 25);
        getContentPane().add(lblDept);

        txtDept = new JTextField();
        txtDept.setBounds(180, 120, 180, 25);
        getContentPane().add(txtDept);

        JButton btnUpdate = new JButton("Update");
        btnUpdate.setBounds(160, 180, 100, 30);
        getContentPane().add(btnUpdate);

        btnUpdate.addActionListener(e -> updateEmployee());
    }

    private void updateEmployee() {
        String name = txtName.getText().trim();
        String ageStr = txtAge.getText().trim();
        String dept = txtDept.getText().trim();

        if (name.isEmpty() || ageStr.isEmpty() || dept.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        int age;
        try {
            age = Integer.parseInt(ageStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid age.");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {
            String sql = "UPDATE employees SET age = ?, department = ? WHERE name = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, age);
            pst.setString(2, dept);
            pst.setString(3, name);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Employee updated successfully!");
                txtName.setText("");
                txtAge.setText("");
                txtDept.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Employee not found.");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
        }
    }
}
