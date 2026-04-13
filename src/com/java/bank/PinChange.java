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
import javax.swing.JPasswordField;

import baseframe.BaseFrame;
import db.MyConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

@SuppressWarnings("serial")
public class PinChange extends BaseFrame implements ActionListener {

    JPasswordField pin1Field, pin2Field;
    JButton changeBtn, backBtn, cancelBtn;
    String pin;

    public PinChange(String pin) {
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

        JLabel text = new JLabel("CHANGE YOUR PIN");
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setForeground(Color.WHITE);
        text.setBounds(250, 290, 400, 30);
        imlabel.add(text);

        JLabel pintext1 = new JLabel("New PIN:");
        pintext1.setFont(new Font("System", Font.BOLD, 16));
        pintext1.setForeground(Color.WHITE);
        pintext1.setBounds(160, 330, 150, 30);
        imlabel.add(pintext1);

        pin1Field = new JPasswordField();
        pin1Field.setFont(new Font("System", Font.BOLD, 18));
        pin1Field.setBounds(330, 330, 150, 30);
        imlabel.add(pin1Field);

        JLabel pintext2 = new JLabel("Re-Enter PIN:");
        pintext2.setFont(new Font("System", Font.BOLD, 16));
        pintext2.setForeground(Color.WHITE);
        pintext2.setBounds(160, 370, 180, 30);
        imlabel.add(pintext2);

        pin2Field = new JPasswordField();
        pin2Field.setFont(new Font("System", Font.BOLD, 18));
        pin2Field.setBounds(330, 370, 150, 30);
        imlabel.add(pin2Field);

        changeBtn = new JButton("Change");
        changeBtn.setBounds(170, 415, 150, 30);
        imlabel.add(changeBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(350, 415, 150, 30);
        imlabel.add(backBtn);

        cancelBtn = new JButton("Cancel");
        cancelBtn.setBounds(350, 455, 150, 30);
        imlabel.add(cancelBtn);

        changeBtn.addActionListener(this);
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
        } else if (e.getSource() == changeBtn) {
            String npin = new String(pin1Field.getPassword());
            String rpin = new String(pin2Field.getPassword());

            if (npin.isEmpty() || rpin.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter new PIN in both fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!npin.equals(rpin)) {
                JOptionPane.showMessageDialog(this, "Entered PIN does not match", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                int p = Integer.parseInt(npin);
                if (p < 0 || npin.length() != 4) {
                    JOptionPane.showMessageDialog(this, "PIN must be 4 digits", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                
                Connection conn = MyConnection.getConnection();
                
                PreparedStatement ps1 = conn.prepareStatement("UPDATE login SET pinno = ? WHERE pinno = ?");
                ps1.setString(1, npin);
                ps1.setString(2, pin);
                ps1.executeUpdate();
                
                PreparedStatement ps2 = conn.prepareStatement("UPDATE bank SET pin = ? WHERE pin = ?");
                ps2.setString(1, npin);
                ps2.setString(2, pin);
                ps2.executeUpdate();

                JOptionPane.showMessageDialog(this, "PIN changed successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                new Transaction(npin); // the new PIN
                dispose();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error Occurred", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
