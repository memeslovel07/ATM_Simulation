package com.java.bank;

import java.awt.Font;
import java.awt.Image;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.ButtonGroup;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;

import baseframe.BaseFrame;
import db.MyConnection;

@SuppressWarnings("serial")
public class SignupThree extends BaseFrame implements ActionListener {

	// form no from previous page
	String formno;

	// Account type
	JRadioButton saving, fixed, current, recurring;
	ButtonGroup accountTypeGroup;

	// Services
	JCheckBox atmCard, internetBanking, mobileBanking, emailSms, chequeBook, eStatement, declaration;

	// Buttons
	JButton submit, cancel;

	// Data
	String accountType, services, cardNumber, pinNumber;

	public SignupThree(String formno) {

		this.formno = formno;

		setSize(800, 800);
		setLocation(300, 10);
		setLayout(null);

		// ----- Logo -----
		ImageIcon image1 = new ImageIcon(getClass().getResource("icons/bank.png"));
		Image i2 = image1.getImage().getScaledInstance(90, 100, Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);

		JLabel imlabel = new JLabel();
		imlabel.setIcon(i3);
		imlabel.setBounds(85, 20, 90, 100);
		add(imlabel);

		// ----- Heading -----
		JLabel heading = new JLabel("Page 3: Account Details");
		heading.setFont(new Font("Raleways", Font.BOLD, 28));
		heading.setBounds(230, 40, 400, 60);
		add(heading);

		// ----- Form no -----
		JLabel formnoLabel = new JLabel("Application Form NO: " + formno);
		formnoLabel.setFont(new Font("Raleways", Font.BOLD, 22));
		formnoLabel.setBounds(230, 90, 400, 40);
		add(formnoLabel);

		// ===== ACCOUNT TYPE =====
		JLabel accountTypeLabel = new JLabel("Account Type");
		accountTypeLabel.setFont(new Font("Raleways", Font.BOLD, 22));
		accountTypeLabel.setBounds(100, 150, 200, 30);
		add(accountTypeLabel);

		saving = new JRadioButton("Saving Account");
		fixed = new JRadioButton("Fixed Deposit Account");
		current = new JRadioButton("Current Account");
		recurring = new JRadioButton("Recurring Deposit Account");

		saving.setFont(new Font("Raleways", Font.PLAIN, 18));
		fixed.setFont(new Font("Raleways", Font.PLAIN, 18));
		current.setFont(new Font("Raleways", Font.PLAIN, 18));
		recurring.setFont(new Font("Raleways", Font.PLAIN, 18));

		saving.setBounds(120, 190, 200, 25);
		fixed.setBounds(380, 190, 250, 25);
		current.setBounds(120, 220, 200, 25);
		recurring.setBounds(380, 220, 260, 25);

		saving.setOpaque(false);
		fixed.setOpaque(false);
		current.setOpaque(false);
		recurring.setOpaque(false);

		accountTypeGroup = new ButtonGroup();
		accountTypeGroup.add(saving);
		accountTypeGroup.add(fixed);
		accountTypeGroup.add(current);
		accountTypeGroup.add(recurring);

		add(saving);
		add(fixed);
		add(current);
		add(recurring);

		// ===== CARD NUMBER & PIN =====
		// Generate random card and pin
		Random rn = new Random();
		long base = 5040936000000000L;
		long extra = Math.abs(rn.nextLong() % 90000000L) + 10000000L; // 8 digits
		cardNumber = String.valueOf(base + extra); // 16 digit

		pinNumber = String.valueOf(Math.abs(rn.nextInt(9000)) + 1000); // 4 digit

		JLabel cardLabel = new JLabel("Card Number");
		cardLabel.setFont(new Font("Raleways", Font.BOLD, 22));
		cardLabel.setBounds(100, 270, 200, 30);
		add(cardLabel);

		JLabel cardValue = new JLabel("XXXX-XXXX-XXXX-" + cardNumber.substring(12));
		cardValue.setFont(new Font("Raleways", Font.BOLD, 22));
		cardValue.setBounds(320, 270, 320, 30);
		add(cardValue);

		JLabel cardHint = new JLabel("Your 16 Digit Card Number");
		cardHint.setFont(new Font("Raleways", Font.PLAIN, 14));
		cardHint.setBounds(320, 300, 250, 20);
		add(cardHint);

		JLabel pinLabel = new JLabel("PIN:");
		pinLabel.setFont(new Font("Raleways", Font.BOLD, 22));
		pinLabel.setBounds(100, 330, 200, 30);
		add(pinLabel);

		JLabel pinValue = new JLabel("XXXX"); // don’t show real PIN
		pinValue.setFont(new Font("Raleways", Font.BOLD, 22));
		pinValue.setBounds(320, 330, 100, 30);
		add(pinValue);

		JLabel pinHint = new JLabel("Your 4 Digit Password");
		pinHint.setFont(new Font("Raleways", Font.PLAIN, 14));
		pinHint.setBounds(320, 360, 200, 20);
		add(pinHint);

		// ===== SERVICES REQUIRED =====
		JLabel servicesLabel = new JLabel("Services Required:");
		servicesLabel.setFont(new Font("Raleways", Font.BOLD, 22));
		servicesLabel.setBounds(100, 400, 250, 30);
		add(servicesLabel);

		atmCard = new JCheckBox("ATM CARD");
		internetBanking = new JCheckBox("Internet Banking");
		mobileBanking = new JCheckBox("Mobile Banking");
		emailSms = new JCheckBox("EMAIL & SMS Alerts");
		chequeBook = new JCheckBox("Cheque Book");
		eStatement = new JCheckBox("E-Statement");

		atmCard.setFont(new Font("Raleways", Font.PLAIN, 18));
		internetBanking.setFont(new Font("Raleways", Font.PLAIN, 18));
		mobileBanking.setFont(new Font("Raleways", Font.PLAIN, 18));
		emailSms.setFont(new Font("Raleways", Font.PLAIN, 18));
		chequeBook.setFont(new Font("Raleways", Font.PLAIN, 18));
		eStatement.setFont(new Font("Raleways", Font.PLAIN, 18));

		atmCard.setBounds(120, 440, 180, 25);
		mobileBanking.setBounds(120, 480, 180, 25);
		chequeBook.setBounds(120, 520, 180, 25);

		internetBanking.setBounds(380, 440, 200, 25);
		emailSms.setBounds(380, 480, 220, 25);
		eStatement.setBounds(380, 520, 200, 25);

		atmCard.setOpaque(false);
		internetBanking.setOpaque(false);
		mobileBanking.setOpaque(false);
		emailSms.setOpaque(false);
		chequeBook.setOpaque(false);
		eStatement.setOpaque(false);

		add(atmCard);
		add(internetBanking);
		add(mobileBanking);
		add(emailSms);
		add(chequeBook);
		add(eStatement);

		// ===== Declaration =====
		declaration = new JCheckBox(
				"I hereby declare that the above entered details are correct to the best of my knowledge");
		declaration.setFont(new Font("Raleways", Font.PLAIN, 14));
		declaration.setBounds(80, 580, 650, 25);
		declaration.setOpaque(false);
		add(declaration);

		// ===== Buttons =====
		submit = new JButton("Submit");
		submit.setFont(new Font("Raleways", Font.BOLD, 20));
		submit.setBounds(580, 650, 120, 35);
		submit.setBackground(Color.BLACK);
		submit.setForeground(Color.WHITE);
		submit.addActionListener(this);
		add(submit);

		cancel = new JButton("Cancel");
		cancel.setFont(new Font("Raleways", Font.BOLD, 20));
		cancel.setBounds(430, 650, 120, 35);
		cancel.setBackground(Color.GRAY);
		cancel.setForeground(Color.WHITE);
		cancel.addActionListener(this);
		add(cancel);

		setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == submit) {

			// ---- account type ----
			if (saving.isSelected()) {
				accountType = "Saving Account";
			} else if (fixed.isSelected()) {
				accountType = "Fixed Deposit Account";
			} else if (current.isSelected()) {
				accountType = "Current Account";
			} else if (recurring.isSelected()) {
				accountType = "Recurring Deposit Account";
			} else {
				accountType = "";
			}

			// ---- services ----
			StringBuilder sb = new StringBuilder();
			if (atmCard.isSelected())
				sb.append("ATM CARD, ");
			if (internetBanking.isSelected())
				sb.append("Internet Banking, ");
			if (mobileBanking.isSelected())
				sb.append("Mobile Banking, ");
			if (emailSms.isSelected())
				sb.append("EMAIL & SMS Alerts, ");
			if (chequeBook.isSelected())
				sb.append("Cheque Book, ");
			if (eStatement.isSelected())
				sb.append("E-Statement, ");

			if (sb.length() > 0) {
				sb.setLength(sb.length() - 2); // remove last ", "
			}
			services = sb.toString();

			// check declaration
			if (!declaration.isSelected()) {
				JOptionPane.showMessageDialog(this, "Please check the declaration box.");
				return;
			}

			MyConnection.getConnection();
			String query = "INSERT INTO SignupThree(formno, accountType, cardNumber, pin, services) VALUES('" + formno
					+ "','" + accountType + "','" + cardNumber + "','" + pinNumber + "','" + services + "')";
			MyConnection.ps(query);
			String query2 = "INSERT into login( cardno, pinno) VALUES('" + cardNumber + "','" + pinNumber + "')";
			MyConnection.ps(query2);
			new Login();
			this.dispose();

			JOptionPane.showMessageDialog(null, "Card Number:"+cardNumber+"\n Pin:"+pinNumber);
		} else if (e.getSource() == cancel) {
			new Login();
			this.dispose();
		}
	}
}
