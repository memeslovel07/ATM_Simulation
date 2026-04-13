package com.java.bank;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

import baseframe.BaseFrame;
import db.MyConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@SuppressWarnings("serial")
public class BalanceEnquiry extends BaseFrame implements ActionListener {

    JButton backBtn;
    String pin;

    public BalanceEnquiry(String pin) {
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

        int balance = 0; 
        try {
            Connection conn = MyConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM bank WHERE pin = ?");
            ps.setString(1, pin);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                if (rs.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(rs.getString("amount"));
                } else {
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel text = new JLabel("Your Current Account Balance is");
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setForeground(Color.WHITE);
        text.setBounds(180, 290, 400, 30);
        imlabel.add(text);

        JLabel balText = new JLabel("Rs " + balance);
        balText.setFont(new Font("System", Font.BOLD, 18));
        balText.setForeground(Color.WHITE);
        balText.setBounds(180, 340, 400, 30);
        imlabel.add(balText);

        backBtn = new JButton("Back");
        backBtn.setBounds(350, 415, 150, 30);
        imlabel.add(backBtn);

        backBtn.addActionListener(this);

        setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backBtn) {
            new Transaction(pin);
            dispose();
        }
    }
}
