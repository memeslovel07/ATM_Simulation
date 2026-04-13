package com.java.bank;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;

import baseframe.BaseFrame;
import db.MyConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@SuppressWarnings("serial")
public class MiniStatement extends BaseFrame implements ActionListener {

    JButton backBtn;
    String pin;

    public MiniStatement(String pin) {
        this.pin = pin;
        setSize(400, 600);
        setLocation(20, 20);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel text = new JLabel("Indian Bank");
        text.setFont(new Font("System", Font.BOLD, 18));
        text.setBounds(150, 20, 200, 20);
        add(text);

        JLabel card = new JLabel("Card Number: XXXX-XXXX-XXXX-XXXX");
        card.setBounds(20, 80, 300, 20);
        add(card);

        JLabel mini = new JLabel();
        mini.setBounds(20, 140, 350, 200);
        add(mini);

        int balance = 0;
        try {
            Connection conn = MyConnection.getConnection();
            
            // Get Card number
            PreparedStatement psCard = conn.prepareStatement("SELECT cardno FROM login WHERE pinno = ?");
            psCard.setString(1, pin);
            ResultSet rsCard = psCard.executeQuery();
            if (rsCard.next()) {
                String c = rsCard.getString("cardno");
                card.setText("Card Number: " + c.substring(0, 4) + "XXXXXXXX" + c.substring(12));
            }

            // Get Transactions
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM bank WHERE pin = ?");
            ps.setString(1, pin);
            ResultSet rs = ps.executeQuery();
            StringBuilder sb = new StringBuilder("<html>");
            while (rs.next()) {
                sb.append(rs.getString("date")).append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;")
                  .append(rs.getString("type")).append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;")
                  .append(rs.getString("amount")).append("<br><br>");
                
                if (rs.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(rs.getString("amount"));
                } else {
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }
            sb.append("</html>");
            mini.setText(sb.toString());
            
        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel bal = new JLabel("Your current account balance is Rs " + balance);
        bal.setBounds(20, 400, 300, 20);
        add(bal);

        backBtn = new JButton("Back");
        backBtn.setBounds(150, 500, 100, 30);
        backBtn.addActionListener(this);
        add(backBtn);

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
