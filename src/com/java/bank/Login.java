package com.java.bank;

import javax.swing.*;

import baseframe.BaseFrame;
import db.MyConnection;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@SuppressWarnings("serial")
public class Login extends BaseFrame implements ActionListener {

	JButton login, signup, clear;
	JTextField txtcard, txtpin;

	@SuppressWarnings("static-access")
	public Login() {

		setSize(750, 400);
		setLocation(350, 200);
		ImageIcon image1 = new ImageIcon(getClass().getResource("icons\\bank.png"));
		Image i2 = image1.getImage().getScaledInstance(90, 100, Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel imlabel = new JLabel(i3);
		JLabel text = new JLabel("Welcome To Sun ATM");

//		imlabel.setIcon(i3);
		add(imlabel);
		imlabel.setBounds(85, 20, 90, 100);
		text.setFont(new Font("Noto Sans", Font.BOLD, 38));
		add(text);
		text.setBounds(250, 30, 450, 80);

		JLabel cardno = new JLabel("Card NO.:");
		text.setFont(new Font("Noto Sans", Font.BOLD, 30));
		add(cardno);
		cardno.setBounds(200, 130, 120, 80);

		txtcard = new JTextField();
		txtcard.setBounds(270, 155, 230, 30);

		add(txtcard);

		JLabel pin = new JLabel("    Pin:");
		text.setFont(new Font("Noto Sans", Font.BOLD, 30));
		add(pin);
		pin.setBounds(200, 170, 600, 80);

		txtpin = new JTextField();
		txtpin.setBounds(270, 195, 230, 30);
		add(txtpin);

		login = new JButton("SIGN IN");
		login.setBounds(270, 240, 100, 30);
		add(login);
		login.setBackground(getBackground().black);
		login.setForeground(getForeground().white);
		login.addActionListener(this);

		clear = new JButton("CLEAR");
		clear.setBounds(400, 240, 100, 30);
		add(clear);
		clear.setBackground(getBackground().black);
		clear.setForeground(getForeground().white);
		clear.addActionListener(this);

		signup = new JButton("SIGN UP");
		signup.setBounds(270, 300, 235, 30);
		add(signup);
		signup.setBackground(getBackground().black);
		signup.setForeground(getForeground().white);
		signup.addActionListener(this);

		setVisible(true);

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == clear) {
			txtcard.setText("");
			txtpin.setText("");
		} else if (e.getSource() == login) {

		    String cardno = txtcard.getText().trim();
		    String pinno = txtpin.getText().trim();

		    if (cardno.isEmpty() || pinno.isEmpty()) {
		        JOptionPane.showMessageDialog(
		                this,
		                "Please enter Card Number and PIN",
		                "Input Error",
		                JOptionPane.WARNING_MESSAGE
		        );
		        return;
		    }

		    Connection conn = MyConnection.getConnection();

		    try {
		        PreparedStatement ps = conn.prepareStatement(
		                "SELECT * FROM login WHERE cardno=? AND pinno=?"
		        );
		        ps.setString(1, cardno);
		        ps.setString(2, pinno);

		        ResultSet rs = ps.executeQuery();

		        if (rs.next()) {
		            // SUCCESS → show loading
		            Loading load = new Loading(this);

		            new Thread(() -> {
		                try {
		                    Thread.sleep(2000);
		                } catch (InterruptedException ex) {
		                    ex.printStackTrace();
		                }

		                load.dispose();
		                new Transaction(pinno);
		                dispose();
		            }).start();

		            load.setVisible(true);

		        } else {
		            // ❌ WRONG CARD / PIN
		            JOptionPane.showMessageDialog(
		                    this,
		                    "Invalid Card Number or PIN",
		                    "Login Failed",
		                    JOptionPane.ERROR_MESSAGE
		            );
		            txtpin.setText("");
		            txtpin.requestFocus();
		        }

		    } catch (SQLException ex) {
		        ex.printStackTrace();
		        JOptionPane.showMessageDialog(
		                this,
		                "Database Error",
		                "Error",
		                JOptionPane.ERROR_MESSAGE
		        );
		    }
		}

			else if (e.getSource() == signup) {
			SignupOne sign1 = new SignupOne();
			sign1.setVisible(true);
			dispose();

		}

	}

}
