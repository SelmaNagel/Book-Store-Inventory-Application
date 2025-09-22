package com.mbc.java;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

	public class AddRecordShell extends JFrame {
	
		private static final long serialVersionUID = 1L;
		private JPanel contentPane;
		public JTextField tfAuthor;
		public JTextField tfTitle;
		public JTextField tfYear;
		public JButton btnAdd;
		public JButton btnCancel;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddRecordShell frame = new AddRecordShell();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	

	public AddRecordShell() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 663, 387);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(240, 230, 140));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
	
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		tfAuthor = new JTextField();
		tfAuthor.setToolTipText("Add the author Name");
		tfAuthor.setBounds(87, 77, 483, 19);
		contentPane.add(tfAuthor);
		tfAuthor.setColumns(10);
		
		JLabel lblAddBook = new JLabel("Add Book");
		lblAddBook.setForeground(new Color(128, 0, 0));
		lblAddBook.setFont(new Font("Ink Free", Font.BOLD, 40));
		lblAddBook.setBounds(10, 10, 214, 57);
		contentPane.add(lblAddBook);
		
		tfTitle = new JTextField();
		tfTitle.setToolTipText("Add a book title");
		tfTitle.setBounds(87, 123, 483, 19);
		contentPane.add(tfTitle);
		tfTitle.setColumns(10);
		
		tfYear = new JTextField();
		tfYear.setBounds(87, 164, 483, 19);
		contentPane.add(tfYear);
		tfYear.setColumns(10);
		
		JLabel lblAuthor = new JLabel("Author");
		lblAuthor.setFont(new Font("Ink Free", Font.BOLD, 18));
		lblAuthor.setBounds(20, 77, 80, 25);
		contentPane.add(lblAuthor);
		
		btnAdd = new JButton("Add Book");
		btnAdd.setForeground(new Color(128, 128, 0));
		btnAdd.setBackground(new Color(250, 250, 210));
		btnAdd.setFont(new Font("Ink Free", Font.BOLD, 20));
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnAdd.setBounds(126, 223, 178, 43);
		contentPane.add(btnAdd);
		
		btnCancel = new JButton("Cancel");
		btnCancel.setForeground(new Color(128, 128, 0));
		btnCancel.setBackground(new Color(250, 250, 210));
		btnCancel.setFont(new Font("Ink Free", Font.BOLD, 20));
		btnCancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnCancel.setBounds(364, 221, 178, 45);
		contentPane.add(btnCancel);
		
		JLabel lblTitle = new JLabel("Title");
		lblTitle.setFont(new Font("Ink Free", Font.BOLD, 18));
		lblTitle.setBounds(20, 126, 80, 25);
		contentPane.add(lblTitle);
		
		JLabel lblYear = new JLabel("Year");
		lblYear.setFont(new Font("Ink Free", Font.BOLD, 18));
		lblYear.setBounds(20, 167, 80, 25);
		contentPane.add(lblYear);
	}
}
