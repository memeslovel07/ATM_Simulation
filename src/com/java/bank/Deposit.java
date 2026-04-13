package com.java.bank;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import baseframe.BaseFrame;
import db.MyConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Date;

@SuppressWarnings("serial")
public class Deposit extends BaseFrame implements ActionListener {

    JTextField amountField;
    JButton depositBtn, backBtn, cancelBtn;
    String pin;

    public Deposit(String pin) {
        this.pin = pin;

        setSize(900, 900);
        setLocation(300, 0);
        setLayout(null);

        // ATM background
        ImageIcon i1 = new ImageIcon(getClass().getResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);

        JLabel imlabel = new JLabel(i3);
        imlabel.setBounds(0, 0, 900, 900);
        add(imlabel);

        // Screen text
        JLabel text = new JLabel("Enter Amount to Deposit");
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setForeground(Color.WHITE);
        text.setBounds(180, 290, 300, 30);
        imlabel.add(text);

        // Amount field
        amountField = new JTextField();
        amountField.setFont(new Font("System", Font.BOLD, 18));
        amountField.setBounds(180, 340, 300, 30);
        imlabel.add(amountField);

        // Deposit button
        depositBtn = new JButton("Deposit");
        depositBtn.setBounds(170, 415, 150, 30);
        imlabel.add(depositBtn);

        // Back button
        backBtn = new JButton("Back");
        backBtn.setBounds(350, 415, 150, 30);
        imlabel.add(backBtn);

        // Cancel button
        cancelBtn = new JButton("Cancel");
        cancelBtn.setBounds(350, 455, 150, 30);
        imlabel.add(cancelBtn);

        depositBtn.addActionListener(this);
        backBtn.addActionListener(this);
        cancelBtn.addActionListener(this);

        setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == cancelBtn) {
            System.exit(0);

        } else if (e.getSource() == backBtn) {
            new Transaction(pin);
            dispose();

        } else if (e.getSource() == depositBtn) {

            String amt = amountField.getText().trim();

            if (amt.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter amount",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            try {
                int amount = Integer.parseInt(amt);

                if (amount <= 0) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Enter valid amount",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }

                Connection conn = MyConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement("INSERT INTO bank (pin, date, type, amount) VALUES (?, ?, ?, ?)");
                ps.setString(1, pin);
                ps.setString(2, new Date().toString());
                ps.setString(3, "Deposit");
                ps.setString(4, String.valueOf(amount));
                ps.executeUpdate();

                JOptionPane.showMessageDialog(
                        this,
                        "₹ " + amount + " Deposited Successfully",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                new Transaction(pin);
                dispose();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Amount must be numeric",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            } catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
        }
    }
}
