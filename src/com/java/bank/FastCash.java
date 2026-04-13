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

import baseframe.BaseFrame;
import db.MyConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Date;

@SuppressWarnings("serial")
public class FastCash extends BaseFrame implements ActionListener {

    JButton b100, b500, b1000, b2000, b5000, b10000, backBtn;
    String pin;

    public FastCash(String pin) {
        this.pin = pin;
        setSize(900, 900);
        setLocation(300, 0);
        setLayout(null);

        ImageIcon i1 = new ImageIcon(getClass().getResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel imlabel = new JLabel(i3);
        imlabel.setBounds(0, 0, 900, 900);
        add(imlabel);

        JLabel text = new JLabel("SELECT WITHDRAWAL AMOUNT");
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setForeground(Color.WHITE);
        text.setBounds(190, 290, 400, 30);
        imlabel.add(text);

        b100 = new JButton("Rs 100");
        b100.setBounds(170, 415, 150, 30);
        imlabel.add(b100);

        b500 = new JButton("Rs 500");
        b500.setBounds(350, 415, 150, 30);
        imlabel.add(b500);

        b1000 = new JButton("Rs 1000");
        b1000.setBounds(170, 455, 150, 30);
        imlabel.add(b1000);

        b2000 = new JButton("Rs 2000");
        b2000.setBounds(350, 455, 150, 30);
        imlabel.add(b2000);

        b5000 = new JButton("Rs 5000");
        b5000.setBounds(170, 495, 150, 30);
        imlabel.add(b5000);

        b10000 = new JButton("Rs 10000");
        b10000.setBounds(350, 490, 150, 30);
        imlabel.add(b10000);

        backBtn = new JButton("Back");
        backBtn.setBounds(350, 525, 150, 30);
        imlabel.add(backBtn);

        b100.addActionListener(this);
        b500.addActionListener(this);
        b1000.addActionListener(this);
        b2000.addActionListener(this);
        b5000.addActionListener(this);
        b10000.addActionListener(this);
        backBtn.addActionListener(this);

        setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backBtn) {
            new Transaction(pin);
            dispose();
        } else {
            String amountStr = ((JButton) e.getSource()).getText().substring(3);
            try {
                Connection conn = MyConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement("INSERT INTO bank (pin, date, type, amount) VALUES (?, ?, ?, ?)");
                ps.setString(1, pin);
                ps.setString(2, new Date().toString());
                ps.setString(3, "Withdraw");
                ps.setString(4, amountStr);
                ps.executeUpdate();
                
                JOptionPane.showMessageDialog(this, "₹ " + amountStr + " Debited Successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                new Transaction(pin);
                dispose();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}
