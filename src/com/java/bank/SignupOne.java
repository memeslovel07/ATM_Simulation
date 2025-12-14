package com.java.bank;

import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.util.Random;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.ButtonGroup;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import com.toedter.calendar.JDateChooser;

import javax.swing.JScrollPane;
import javax.swing.JRadioButton;

import baseframe.BaseFrame;
import db.MyConnection;

@SuppressWarnings("serial")
public class SignupOne extends BaseFrame implements ActionListener {

	// Text fields
	JTextField nameField, fatherField, emailField, cityField, pinField;

	// Text area
	JTextArea addressArea;

	// Radio buttons
	JRadioButton male, female, otherGender;
	ButtonGroup genderGroup;

	JRadioButton married, unmarried, otherMarital;
	ButtonGroup maritalGroup;

	// Combo box
	JComboBox<String> stateCombo;

	JButton next;
	JDateChooser dobfield;
	Long no;

	@SuppressWarnings("static-access")
	public SignupOne() {

		Random rn = new Random();
		no = Math.abs((rn.nextLong() % 9000L) + 1000L);

		setSize(800, 800);
		setLocation(300, 10);
		setLayout(null); // important for setBounds to work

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
		JLabel formno = new JLabel("Application Form NO: " + no);
		formno.setFont(new Font("Raleways", Font.BOLD, 33));
		formno.setBounds(250, 90, 420, 80);
		add(formno);

		// Info
		JLabel info = new JLabel("Page:1 Personal Details");
		info.setFont(new Font("Raleways", Font.BOLD, 28));
		info.setBounds(300, 130, 350, 80);
		add(info);

		// Name
		JLabel name = new JLabel("Name:");
		name.setFont(new Font("Raleways", Font.BOLD, 20));
		name.setBounds(100, 200, 250, 30);
		add(name);

		nameField = new JTextField();
		nameField.setFont(new Font("Raleways", Font.PLAIN, 18));
		nameField.setBounds(320, 200, 350, 30);
		add(nameField);

		// Father's Name
		JLabel fathername = new JLabel("Father's Name:");
		fathername.setFont(new Font("Raleways", Font.BOLD, 20));
		fathername.setBounds(100, 240, 250, 30);
		add(fathername);

		fatherField = new JTextField();
		fatherField.setFont(new Font("Raleways", Font.PLAIN, 18));
		fatherField.setBounds(320, 240, 350, 30);
		add(fatherField);

		// Date of Birth
		JLabel dob = new JLabel("Date of Birth:");
		dob.setFont(new Font("Raleways", Font.BOLD, 20));
		dob.setBounds(100, 280, 250, 30);
		add(dob);

		dobfield = new JDateChooser();
		dobfield.setFont(new Font("Raleways", Font.PLAIN, 18));
		dobfield.setBounds(320, 280, 200, 30);
		add(dobfield);

		// Gender
		JLabel gender = new JLabel("Gender:");
		gender.setFont(new Font("Raleways", Font.BOLD, 20));
		gender.setBounds(100, 320, 250, 30);
		add(gender);

		male = new JRadioButton("Male");
		female = new JRadioButton("Female");
		otherGender = new JRadioButton("Other");

		male.setBounds(320, 320, 80, 30);
		female.setBounds(410, 320, 90, 30);
		otherGender.setBounds(510, 320, 90, 30);

		male.setFont(new Font("Raleways", Font.PLAIN, 18));
		female.setFont(new Font("Raleways", Font.PLAIN, 18));
		otherGender.setFont(new Font("Raleways", Font.PLAIN, 18));

		// Optional: remove focus border background
		male.setOpaque(false);
		female.setOpaque(false);
		otherGender.setOpaque(false);

		genderGroup = new ButtonGroup();
		genderGroup.add(male);
		genderGroup.add(female);
		genderGroup.add(otherGender);

		add(male);
		add(female);
		add(otherGender);

		// Email Address
		JLabel email = new JLabel("Email Address:");
		email.setFont(new Font("Raleways", Font.BOLD, 20));
		email.setBounds(100, 360, 250, 30);
		add(email);

		emailField = new JTextField();
		emailField.setFont(new Font("Raleways", Font.PLAIN, 18));
		emailField.setBounds(320, 360, 350, 30);
		add(emailField);

		// Marital Status
		JLabel marital = new JLabel("Marital Status:");
		marital.setFont(new Font("Raleways", Font.BOLD, 20));
		marital.setBounds(100, 400, 250, 30);
		add(marital);

		married = new JRadioButton("Married");
		unmarried = new JRadioButton("Unmarried");
		otherMarital = new JRadioButton("Other");

		married.setBounds(320, 400, 100, 30);
		unmarried.setBounds(430, 400, 120, 30);
		otherMarital.setBounds(560, 400, 100, 30);

		married.setFont(new Font("Raleways", Font.PLAIN, 18));
		unmarried.setFont(new Font("Raleways", Font.PLAIN, 18));
		otherMarital.setFont(new Font("Raleways", Font.PLAIN, 18));

		married.setOpaque(false);
		unmarried.setOpaque(false);
		otherMarital.setOpaque(false);

		maritalGroup = new ButtonGroup();
		maritalGroup.add(married);
		maritalGroup.add(unmarried);
		maritalGroup.add(otherMarital);

		add(married);
		add(unmarried);
		add(otherMarital);

		// Address
		JLabel address = new JLabel("Address:");
		address.setFont(new Font("Raleways", Font.BOLD, 20));
		address.setBounds(100, 440, 250, 30);
		add(address);

		addressArea = new JTextArea();
		addressArea.setFont(new Font("Raleways", Font.PLAIN, 18));
		addressArea.setLineWrap(true);
		addressArea.setWrapStyleWord(true);

		JScrollPane addressScroll = new JScrollPane(addressArea);
		addressScroll.setBounds(320, 440, 350, 60);
		add(addressScroll);

		// City
		JLabel city = new JLabel("City:");
		city.setFont(new Font("Raleways", Font.BOLD, 20));
		city.setBounds(100, 510, 250, 30);
		add(city);

		cityField = new JTextField();
		cityField.setFont(new Font("Raleways", Font.PLAIN, 18));
		cityField.setBounds(320, 510, 200, 30);
		add(cityField);

		// State (ComboBox)
		JLabel state = new JLabel("State:");
		state.setFont(new Font("Raleways", Font.BOLD, 20));
		state.setBounds(100, 550, 250, 30);
		add(state);

		String[] states = { "Select State", "Uttar Pradesh", "Delhi", "Maharashtra", "Bihar", "Karnataka", "Other" };
		stateCombo = new JComboBox<>(states);
		stateCombo.setFont(new Font("Raleways", Font.PLAIN, 18));
		stateCombo.setBounds(320, 550, 200, 30);
		add(stateCombo);

		// Pin Code
		JLabel pincode = new JLabel("Pin Code:");
		pincode.setFont(new Font("Raleways", Font.BOLD, 20));
		pincode.setBounds(100, 590, 250, 30);
		add(pincode);

		pinField = new JTextField();
		pinField.setFont(new Font("Raleways", Font.PLAIN, 18));
		pinField.setBounds(320, 590, 200, 30);
		add(pinField);

		// (Optional) Next button
		next = new JButton("Next");
		next.setFont(new Font("Raleways", Font.BOLD, 20));
		next.setBounds(580, 650, 120, 35);
		add(next);
		next.setBackground(getBackground().black);
		next.setForeground(getForeground().white);
		next.addActionListener(this);

		setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// Get TextField values
		// Global variables to store form data
		String name, fatherName, dob, gender, email, maritalStatus;
		String address, city, state, pin;

		name = nameField.getText();
		fatherName = fatherField.getText();
		email = emailField.getText();
		city = cityField.getText();
		pin = pinField.getText();

		// Get Date from JDateChooser
		if (dobfield.getDate() != null) {
			dob = ((JTextField) dobfield.getDateEditor().getUiComponent()).getText();
		} else {
			dob = "";
		}

		// Get Gender
		if (male.isSelected()) {
			gender = "Male";
		} else if (female.isSelected()) {
			gender = "Female";
		} else if (otherGender.isSelected()) {
			gender = "Other";
		} else {
			gender = "";
		}

		// Get Marital Status
		if (married.isSelected()) {
			maritalStatus = "Married";
		} else if (unmarried.isSelected()) {
			maritalStatus = "Unmarried";
		} else if (otherMarital.isSelected()) {
			maritalStatus = "Other";
		} else {
			maritalStatus = "";
		}

		// Get Address
		address = addressArea.getText();

		// Get State from ComboBox
		state = (String) stateCombo.getSelectedItem();

		try {
			if (name.equals("")) {
				JOptionPane.showMessageDialog(null, "Name is Required.");
			} else {
				MyConnection.getConnection();
				String insertQuery = "INSERT INTO signup"
						+ "(formno, name, fathername, dob, gender, email, maritalstatus, address, city, state, pincode) "
						+ "VALUES ('" + no + "','" + name + "','" + fatherName + "','" + dob + "','" + gender + "','"
						+ email + "','" + maritalStatus + "','" + address + "','" + city + "','" + state + "','" + pin
						+ "')";

				MyConnection.ps(insertQuery);

			}

		} catch (Exception e1) {
			e1.printStackTrace();
		}
		String na = "" + no;
		new SignupTwo(na);
		this.dispose();

	}

}
