package com.java.bank;

import java.awt.Font;
import java.awt.Image;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTextField;

import baseframe.BaseFrame;
import db.MyConnection;

@SuppressWarnings("serial")
public class SignupTwo extends BaseFrame implements ActionListener {

	// Form number (coming from SignupOne)
	String formno;

	// Components
	JComboBox<String> religionCombo, categoryCombo, incomeCombo, educationCombo, occupationCombo;
	JTextField panField, aadharField;
	JButton next, back;

	// Strings to store values
	String religion, category, income, education, occupation, pan, aadhar;

	public SignupTwo(String formno) {

		this.formno = formno;

		setSize(800, 800);
		setLocation(300, 10);
		setLayout(null);

		// Logo
		ImageIcon image1 = new ImageIcon(getClass().getResource("icons/bank.png"));
		Image i2 = image1.getImage().getScaledInstance(90, 100, Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);

		JLabel imlabel = new JLabel();
		imlabel.setIcon(i3);
		imlabel.setBounds(85, 20, 90, 100);
		add(imlabel);

		// Heading
		JLabel text = new JLabel("Welcome To Sun ATM");
		text.setFont(new Font("Noto Sans", Font.BOLD, 38));
		text.setBounds(250, 30, 450, 80);
		add(text);

		// Form number
		JLabel formnoLabel = new JLabel("Application Form NO: " + formno);
		formnoLabel.setFont(new Font("Raleways", Font.BOLD, 33));
		formnoLabel.setBounds(200, 90, 460, 80);
		add(formnoLabel);

		// Info
		JLabel info = new JLabel("Page:2 Additional Details");
		info.setFont(new Font("Raleways", Font.BOLD, 28));
		info.setBounds(260, 130, 350, 80);
		add(info);

		// Religion
		JLabel religionLabel = new JLabel("Religion:");
		religionLabel.setFont(new Font("Raleways", Font.BOLD, 20));
		religionLabel.setBounds(100, 220, 200, 30);
		add(religionLabel);

		String[] religions = { "Select", "Hindu", "Muslim", "Sikh", "Christian", "Other" };
		religionCombo = new JComboBox<>(religions);
		religionCombo.setFont(new Font("Raleways", Font.PLAIN, 18));
		religionCombo.setBounds(320, 220, 250, 30);
		add(religionCombo);

		// Category
		JLabel categoryLabel = new JLabel("Category:");
		categoryLabel.setFont(new Font("Raleways", Font.BOLD, 20));
		categoryLabel.setBounds(100, 260, 200, 30);
		add(categoryLabel);

		String[] categories = { "Select", "General", "OBC", "SC", "ST", "Other" };
		categoryCombo = new JComboBox<>(categories);
		categoryCombo.setFont(new Font("Raleways", Font.PLAIN, 18));
		categoryCombo.setBounds(320, 260, 250, 30);
		add(categoryCombo);

		// Income
		JLabel incomeLabel = new JLabel("Income:");
		incomeLabel.setFont(new Font("Raleways", Font.BOLD, 20));
		incomeLabel.setBounds(100, 300, 200, 30);
		add(incomeLabel);

		String[] incomes = { "Select", "Null", "< 1,50,000", "1,50,000 - 2,50,000", "2,50,000 - 5,00,000",
				"> 5,00,000" };
		incomeCombo = new JComboBox<>(incomes);
		incomeCombo.setFont(new Font("Raleways", Font.PLAIN, 18));
		incomeCombo.setBounds(320, 300, 250, 30);
		add(incomeCombo);

		// Education
		JLabel educationLabel = new JLabel("Education:");
		educationLabel.setFont(new Font("Raleways", Font.BOLD, 20));
		educationLabel.setBounds(100, 340, 200, 30);
		add(educationLabel);

		String[] educations = { "Select", "Non-Graduate", "Graduate", "Post-Graduate", "Doctorate", "Others" };
		educationCombo = new JComboBox<>(educations);
		educationCombo.setFont(new Font("Raleways", Font.PLAIN, 18));
		educationCombo.setBounds(320, 340, 250, 30);
		add(educationCombo);

		// Occupation
		JLabel occupationLabel = new JLabel("Occupation:");
		occupationLabel.setFont(new Font("Raleways", Font.BOLD, 20));
		occupationLabel.setBounds(100, 380, 200, 30);
		add(occupationLabel);

		String[] occupations = { "Select", "Salaried", "Self-Employed", "Business", "Student", "Retired", "Others" };
		occupationCombo = new JComboBox<>(occupations);
		occupationCombo.setFont(new Font("Raleways", Font.PLAIN, 18));
		occupationCombo.setBounds(320, 380, 250, 30);
		add(occupationCombo);

		// PAN Number
		JLabel panLabel = new JLabel("PAN Number:");
		panLabel.setFont(new Font("Raleways", Font.BOLD, 20));
		panLabel.setBounds(100, 420, 200, 30);
		add(panLabel);

		panField = new JTextField();
		panField.setFont(new Font("Raleways", Font.PLAIN, 18));
		panField.setBounds(320, 420, 250, 30);
		add(panField);

		// Aadhar Number
		JLabel aadharLabel = new JLabel("Aadhar Number:");
		aadharLabel.setFont(new Font("Raleways", Font.BOLD, 20));
		aadharLabel.setBounds(100, 460, 200, 30);
		add(aadharLabel);

		aadharField = new JTextField();
		aadharField.setFont(new Font("Raleways", Font.PLAIN, 18));
		aadharField.setBounds(320, 460, 250, 30);
		add(aadharField);

		// Next button
		next = new JButton("Next");
		next.setFont(new Font("Raleways", Font.BOLD, 20));
		next.setBounds(580, 650, 120, 35);
		next.setBackground(Color.BLACK);
		next.setForeground(Color.WHITE);
		next.addActionListener(this);
		add(next);

		// (Optional) Back button
		back = new JButton("Back");
		back.setFont(new Font("Raleways", Font.BOLD, 20));
		back.setBounds(430, 650, 120, 35);
		back.setBackground(Color.GRAY);
		back.setForeground(Color.WHITE);
		back.addActionListener(this);
		add(back);

		setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == next) {

			// Read values into Strings
			religion = (String) religionCombo.getSelectedItem();
			category = (String) categoryCombo.getSelectedItem();
			income = (String) incomeCombo.getSelectedItem();
			education = (String) educationCombo.getSelectedItem();
			occupation = (String) occupationCombo.getSelectedItem();
			pan = panField.getText();
			aadhar = aadharField.getText();

			 MyConnection.getConnection();

			String query = "INSERT INTO SignupTwo (formno,religion,category,income,education,occupation,pan_no,aadhar_no) VALUES ('"
					+ formno + "','" + religion + "','" + category + "','" + income + "','" + education + "','"
					+ occupation + "','" + pan + "','" + aadhar + "')";
			MyConnection.ps(query);
			 new SignupThree(formno);
			this.dispose();
		}

		if (e.getSource() == back) {
			// Go back to SignupOne if you want
			// new SignupOne();
			// setVisible(false);
		}
	}
}
