package project;

import javax.swing.*;

import java.awt.EventQueue;
import java.awt.event.*;
import java.sql.*;

public class viewemployee extends JFrame {

    private static final long serialVersionUID = 1L;
    private JTextField txtName;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                viewemployee frame = new viewemployee();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public viewemployee() {
        setTitle("View Employee");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 400, 200);
        setLocationRelativeTo(null);
        getContentPane().setLayout(null);

        JLabel lblName = new JLabel("Enter Name:");
        lblName.setBounds(50, 40, 100, 25);
        getContentPane().add(lblName);

        txtName = new JTextField();
        txtName.setBounds(160, 40, 160, 25);
        getContentPane().add(txtName);

        JButton btnView = new JButton("View");
        btnView.setBounds(140, 90, 100, 30);
        getContentPane().add(btnView);

        btnView.addActionListener(e -> viewEmployee());
    }

    private void viewEmployee() {
        String name = txtName.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter the employee's name.");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM employees WHERE name = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, name);

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                int age = rs.getInt("age");
                String dept = rs.getString("department");

                String info = "Name: " + name + "\nAge: " + age + "\nDepartment: " + dept;
                JOptionPane.showMessageDialog(this, info);
            } else {
                JOptionPane.showMessageDialog(this, "Employee not found.");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
        }
    }
}
