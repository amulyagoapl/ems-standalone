package project;

import javax.swing.*;

import java.awt.EventQueue;
import java.awt.event.*;
import java.sql.*;

public class deleteframe extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtName;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				deleteframe frame = new deleteframe();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public deleteframe() {
		setTitle("Delete Employee by Name");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 250);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setLayout(null);
		setContentPane(contentPane);

		JLabel lblName = new JLabel("Enter Employee Name to Delete:");
		lblName.setBounds(50, 50, 220, 25);
		contentPane.add(lblName);

		txtName = new JTextField();
		txtName.setBounds(250, 50, 130, 25);
		contentPane.add(txtName);
		txtName.setColumns(10);

		JButton btnDelete = new JButton("Delete");
		btnDelete.setBounds(160, 100, 100, 30);
		contentPane.add(btnDelete);

		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				deleteEmployee();
			}
		});
	}

	private void deleteEmployee() {
		String name = txtName.getText().trim();

		if (name.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Please enter Employee Name.");
			return;
		}

		try (Connection con = DBConnection.getConnection()) {
			String sql = "DELETE FROM employees WHERE name = ?";
			PreparedStatement pst = con.prepareStatement(sql);
			pst.setString(1, name);

			int rows = pst.executeUpdate();
			if (rows > 0) {
				JOptionPane.showMessageDialog(this, "Employee(s) deleted successfully.");
				txtName.setText("");
			} else {
				JOptionPane.showMessageDialog(this, "No employee found with this name.");
			}
		} catch (Exception ex) {
			ex.printStackTrace();
			JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
		}
	}
}
