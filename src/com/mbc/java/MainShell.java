package com.mbc.java;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class MainShell {

	private JFrame frame;
	private JTable table;
	private static SqliteDB db;
	private DefaultTableModel tableModel = new DefaultTableModel();

	public static void main(String[] args) {
		db = new SqliteDB();
		db.listBooks();
		//db.getValue (3,2);
		//db.addNewBook("SCRUM", "Jeff Sutherland", 2019);
		
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainShell window = new MainShell();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}


	public MainShell() {
		initialize();

	}

	private void initialize() {
		frame = new JFrame();
		frame.getContentPane().setBackground(new Color(240, 230, 140));
		frame.setTitle("Book Store Inventory");
		frame.setBounds(100, 100, 691, 391);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		frame.setResizable(false);
		
		JLabel lblBookStore = new JLabel("Book Store Inventory");
		lblBookStore.setForeground(new Color(128, 0, 0));
		lblBookStore.setFont(new Font("Ink Free", Font.BOLD, 35));
		lblBookStore.setBounds(30, 41, 512, 43);
		frame.getContentPane().add(lblBookStore);
		
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(30, 94, 583, 155);
		frame.getContentPane().add(scrollPane);
		
		table = new JTable();
		
		tableModel.addColumn("ID");
		tableModel.addColumn("Autor");
		tableModel.addColumn("Title");
		tableModel.addColumn("year");
		tableModel.addColumn("date");
		
		table = new JTable(tableModel);
		
		updateTable();
		
		scrollPane.setViewportView(table);
		
		JButton btnAddBook = new JButton("Add New Book");
		btnAddBook.setForeground(new Color(128, 128, 0));
		btnAddBook.setBackground(new Color(250, 250, 210));
		btnAddBook.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AddRecordShell addShell = new AddRecordShell();
				addShell.setVisible(true);
				addShell.setResizable(false);
				frame.setEnabled(false);
				
				addShell.btnCancel.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						addShell.setVisible(false);
						frame.setEnabled(true);
						frame.toFront();
						
					}
						
				});
				
				addShell.btnAdd.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						int newYear;
						//
						String newAuthor = addShell.tfAuthor.getText();
						String newTitle = addShell.tfTitle.getText();
						//
						if(newAuthor == "" || newTitle == "") {
							JOptionPane.showMessageDialog(addShell, "Please enter details for all fields", "Insufficent Data", 0);
						}
						else {
							try {
								//
								newYear = Integer.parseInt(addShell.tfYear.getText());
								//
								db.addNewBook(newAuthor, newTitle, newYear);
								//
								updateTable();
								addShell.setVisible(false);
								frame.setEnabled(true);
								frame.toFront();
								
							} catch (NumberFormatException e1) {
								//
								JOptionPane.showMessageDialog(addShell, "Please enter a valig integer fotmat", "Invalid Data", 0);
							}
						}
			
					}
					
				});
			}
		});
		btnAddBook.setFont(new Font("Ink Free", Font.BOLD, 20));
		btnAddBook.setBounds(30, 278, 164, 43);
		frame.getContentPane().add(btnAddBook);
		
		JButton btnRemoveBook = new JButton("Remove Book");
		btnRemoveBook.setToolTipText("Press to remove the book");
		btnRemoveBook.setBackground(new Color(250, 250, 210));
		btnRemoveBook.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int selectedRow = table.getSelectedRow();
				System.out.println("The selected row = " + selectedRow);
				
				if(selectedRow == -1) {
					JOptionPane.showMessageDialog(frame,
							"You must select row to delete ","Invalid selection", 2);
				}  
				else {
					int selectedId = Integer.parseInt(db.getValue(1, selectedRow + 1));
					System.out.println("The selected ID = " + selectedId);
					String selectedBook = db.getValue(3, selectedRow + 1);
					String confirmMessage = " Are you sure you want to delete " + selectedBook + " from the database";
					System.out.println(confirmMessage);
					
					int confirmed = JOptionPane.showConfirmDialog(frame, confirmMessage, "Conformation", 0);
					
					if (confirmed == 0) {
						db.removeBook(selectedId);
						JOptionPane.showMessageDialog(frame,
								selectedBook + " has been removed from the database. ","Invalid selection", 1);
						updateTable();
					}
				}
			}
		});
		btnRemoveBook.setForeground(new Color(128, 128, 0));
		btnRemoveBook.setFont(new Font("Ink Free", Font.BOLD, 20));
		btnRemoveBook.setBounds(239, 278, 164, 43);
		frame.getContentPane().add(btnRemoveBook);
		
		JButton btnClose = new JButton("Close");
		btnClose.setBackground(new Color(250, 250, 210));
		btnClose.setForeground(new Color(128, 128, 0));
		btnClose.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				int exitInt = JOptionPane.showConfirmDialog(frame, "Are you sure you wish to quit", "Confirmation", JOptionPane.YES_NO_OPTION);
		
			       // Checking if the user clicked "Yes" (option 0)
			       if (exitInt == 0) {
			           // Exiting the application
			           System.exit(0);
			       }
			}
		});
		btnClose.setFont(new Font("Ink Free", Font.BOLD, 20));
		btnClose.setBounds(453, 278, 164, 43);
		frame.getContentPane().add(btnClose);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setBounds(432, 25, 96, 43);
		frame.getContentPane().add(lblNewLabel);
	}
	private void updateTable() {
		//taking inf from the 
		tableModel.setRowCount(0);
		
		int numberOfRows = db.countRows();
		
		for (int row = 1; row < numberOfRows; row++) {
			Object newRow[] = new Object[5];
			newRow[0] = db.getValue(1, row);
			newRow[1] = db.getValue(2, row);
			newRow[2] = db.getValue(3, row);
			newRow[3] = db.getValue(4, row);
			newRow[4] = db.getValue(5, row);
			
			tableModel.addRow(newRow);
		}
	}
}