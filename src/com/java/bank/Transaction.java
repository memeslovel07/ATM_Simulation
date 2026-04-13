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

@SuppressWarnings("serial")
public class Transaction extends BaseFrame implements ActionListener {

	JButton deposit, withdraw, fastCash, miniStatement, pinChange, balance, exit;
    String pin;

	public Transaction(String pin) {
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
		JLabel text = new JLabel("Please Select Your Transaction");
		text.setFont(new Font("System", Font.BOLD, 16));
		text.setForeground(Color.WHITE);
		text.setBounds(160, 290, 400, 30);
		imlabel.add(text);

		// Left buttons
		deposit = new JButton("Deposit");
		deposit.setBounds(170, 415, 150, 30);
		imlabel.add(deposit);

		withdraw = new JButton("Withdraw");
		withdraw.setBounds(170, 455, 150, 30);
		imlabel.add(withdraw);

		fastCash = new JButton("Fast Cash");
		fastCash.setBounds(170, 495, 150, 30);
		imlabel.add(fastCash);

		// Right buttons
		miniStatement = new JButton("Mini Statement");
		miniStatement.setBounds(350, 415, 150, 30);
		imlabel.add(miniStatement);

		pinChange = new JButton("Pin Change");
		pinChange.setBounds(350, 455, 150, 30);
		imlabel.add(pinChange);

		balance = new JButton("Balance Enquiry");
		balance.setBounds(350, 490, 150, 30);
		imlabel.add(balance);

		// Exit button
		exit = new JButton("Exit");
		exit.setBounds(350, 525, 150, 30);
		imlabel.add(exit);

		// Add listeners
		deposit.addActionListener(this);
		withdraw.addActionListener(this);
		fastCash.addActionListener(this);
		miniStatement.addActionListener(this);
		pinChange.addActionListener(this);
		balance.addActionListener(this);
		exit.addActionListener(this);

		setUndecorated(true);
		setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == exit) {
			System.exit(0);
		} else if (e.getSource() == deposit) {
			new Deposit(pin);
			dispose();
		} else if (e.getSource() == withdraw) {
			new Withdraw(pin);
			dispose();
		} else if (e.getSource() == fastCash) {
			new FastCash(pin);
			dispose();
		} else if (e.getSource() == miniStatement) {
			new MiniStatement(pin);
			dispose();
		} else if (e.getSource() == pinChange) {
			new PinChange(pin);
			dispose();
		} else if (e.getSource() == balance) {
			new BalanceEnquiry(pin);
			dispose();
		}
	}

}
