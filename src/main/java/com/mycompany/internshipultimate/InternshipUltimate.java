/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.internshipultimate;

/**
 *
 * @author KGCAS
 */
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class InternshipUltimate {

    public static void main(String[] args) {
        new LoginPage();
    }
}

class LoginPage extends JFrame {

    JTextField user;
    JPasswordField pass;

    LoginPage() {
        setTitle("Login");
        setSize(300, 200);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(new JLabel("Username:"));
        user = new JTextField(15);
        add(user);

        add(new JLabel("Password:"));
        pass = new JPasswordField(15);
        add(pass);

        JButton loginBtn = new JButton("Login");
        add(loginBtn);

        loginBtn.addActionListener(e -> {
            String u = user.getText();
            String p = new String(pass.getPassword());

            if (u.equals("admin") && p.equals("1234")) {
                new MainSystem();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Login!");
            }
        });

        setVisible(true);
    }
}

class MainSystem extends JFrame {

    JTextField name, email, company, search;
    JComboBox<String> status;
    JTable table;
    DefaultTableModel model;

    MainSystem() {

        setTitle("Internship System Ultimate");
        setSize(800, 500);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Input Fields
        add(new JLabel("Name:"));
        name = new JTextField(10);
        add(name);

        add(new JLabel("Email:"));
        email = new JTextField(10);
        add(email);

        add(new JLabel("Company:"));
        company = new JTextField(10);
        add(company);

        add(new JLabel("Status:"));
        status = new JComboBox<>(new String[]{"Pending", "Approved", "Rejected"});
        add(status);

        // Buttons
        JButton addBtn = new JButton("Add");
        JButton deleteBtn = new JButton("Delete");
        JButton updateBtn = new JButton("Update");
        JButton saveBtn = new JButton("Save File");

        add(addBtn);
        add(deleteBtn);
        add(updateBtn);
        add(saveBtn);

        // Search
        add(new JLabel("Search:"));
        search = new JTextField(10);
        add(search);

        JButton searchBtn = new JButton("Search");
        add(searchBtn);

      
        model = new DefaultTableModel(new String[]{"Name", "Email", "Company", "Status"}, 0);
        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setPreferredSize(new Dimension(750, 250));
        add(sp);

                table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                name.setText(model.getValueAt(row, 0).toString());
                email.setText(model.getValueAt(row, 1).toString());
                company.setText(model.getValueAt(row, 2).toString());
                status.setSelectedItem(model.getValueAt(row, 3));
            }
        });

        // ADD
        addBtn.addActionListener(e -> {
            if (name.getText().isEmpty() || email.getText().isEmpty() || company.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields required!");
                return;
            }

            if (!email.getText().contains("@")) {
                JOptionPane.showMessageDialog(this, "Invalid email!");
                return;
            }

            model.addRow(new Object[]{
                    name.getText(),
                    email.getText(),
                    company.getText(),
                    status.getSelectedItem()
            });

            //  Clear fields after add
            name.setText("");
            email.setText("");
            company.setText("");
            status.setSelectedIndex(0);
        });

        // DELETE
        deleteBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                model.removeRow(row);
            } else {
                JOptionPane.showMessageDialog(this, "Select row!");
            }
        });

        // UPDATE
        updateBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                model.setValueAt(name.getText(), row, 0);
                model.setValueAt(email.getText(), row, 1);
                model.setValueAt(company.getText(), row, 2);
                model.setValueAt(status.getSelectedItem(), row, 3);
            } else {
                JOptionPane.showMessageDialog(this, "Select row!");
            }
        });

        // SEARCH
        searchBtn.addActionListener(e -> {
            String key = search.getText().toLowerCase();
            boolean found = false;

            for (int i = 0; i < table.getRowCount(); i++) {
                String n = model.getValueAt(i, 0).toString().toLowerCase();
                String c = model.getValueAt(i, 2).toString().toLowerCase();

                if (n.contains(key) || c.contains(key)) {
                    table.setRowSelectionInterval(i, i);
                    found = true;
                    break;
                }
            }

            if (!found) {
                JOptionPane.showMessageDialog(this, "No match found!");
            }
        });

        // SAVE FILE (CSV)
        saveBtn.addActionListener(e -> {
            try {
                BufferedWriter bw = new BufferedWriter(new FileWriter("data.csv"));

                for (int i = 0; i < table.getRowCount(); i++) {
                    bw.write(
                            model.getValueAt(i, 0) + "," +
                            model.getValueAt(i, 1) + "," +
                            model.getValueAt(i, 2) + "," +
                            model.getValueAt(i, 3)
                    );
                    bw.newLine();
                }

                bw.close();
                JOptionPane.showMessageDialog(this, "Saved as data.csv!");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        setVisible(true);
    }
}