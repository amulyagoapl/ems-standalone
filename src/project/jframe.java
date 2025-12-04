package project;

import java.awt.EventQueue;
import javax.swing.*;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class jframe extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				jframe frame = new jframe();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public jframe() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 500, 300);
		contentPane = new JPanel();
		contentPane.setLayout(null);
		setContentPane(contentPane);

		JButton btnTitle = new JButton("Employee Management System");
		btnTitle.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		btnTitle.setBounds(100, 20, 280, 25);
		contentPane.add(btnTitle);
		btnTitle.setEnabled(false); // it's just a title

		// Add Employee
		JButton btnAdd = new JButton("Add Employee");
		btnAdd.setFont(new Font("Times New Roman", Font.BOLD, 11));
		btnAdd.setBounds(30, 80, 130, 30);
		contentPane.add(btnAdd);

		// Update Employee
		JButton btnUpdate = new JButton("Update Employee");
		btnUpdate.setFont(new Font("Times New Roman", Font.BOLD, 11));
		btnUpdate.setBounds(180, 80, 140, 30);
		contentPane.add(btnUpdate);

		// Delete Employee
		JButton btnDelete = new JButton("Delete Employee");
		btnDelete.setFont(new Font("Times New Roman", Font.BOLD, 11));
		btnDelete.setBounds(340, 80, 130, 30);
		contentPane.add(btnDelete);

		// View One Employee
		JButton btnView = new JButton("View Employee");
		btnView.setFont(new Font("Times New Roman", Font.BOLD, 11));
		btnView.setBounds(80, 150, 130, 30);
		contentPane.add(btnView);

		// View All Employees
		JButton btnViewAll = new JButton("View All Employees");
		btnViewAll.setFont(new Font("Times New Roman", Font.BOLD, 11));
		btnViewAll.setBounds(250, 150, 160, 30);
		contentPane.add(btnViewAll);

		// ACTION LISTENERS
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				addframe add = new addframe();
				add.setVisible(true);
			}
		});

		btnUpdate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				updateframe update = new updateframe();
				update.setVisible(true);
			}
		});

		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				deleteframe del = new deleteframe();
				del.setVisible(true);
			}
		});

		btnView.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				viewemployee view = new viewemployee();
				view.setVisible(true);
			}
		});

		btnViewAll.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				viewallemployee all = new viewallemployee();
				all.setVisible(true);
			}
		});
	}
}
