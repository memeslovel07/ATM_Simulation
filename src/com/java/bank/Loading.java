package com.java.bank;

import javax.swing.*;
import java.awt.*;

@SuppressWarnings("serial")
public class Loading extends JDialog {

    JProgressBar bar;
    JLabel text;

    public Loading(JFrame parent) {

        super(parent, true); // modal dialog
        setUndecorated(true);
        setSize(300, 120);
        setLocationRelativeTo(parent);
        setLayout(null);

        text = new JLabel("Processing, Please Wait...");
        text.setFont(new Font("System", Font.BOLD, 14));
        text.setBounds(50, 20, 220, 25);
        add(text);

        bar = new JProgressBar();
        bar.setBounds(30, 60, 240, 20);
        bar.setIndeterminate(true); // animation
        add(bar);

        getContentPane().setBackground(Color.WHITE);
    }
}
