package baseframe;

import java.awt.Color;

import javax.swing.*;

@SuppressWarnings("serial")
public class BaseFrame extends JFrame {
	public BaseFrame() {
		ImageIcon image = new ImageIcon(getClass().getResource("icons\\money.png"));
		setIconImage(image.getImage());
		setTitle("Sun ATM");
		setLayout(null);
		setResizable(false);
		getContentPane().setBackground(new Color(173, 216, 230));
		setDefaultCloseOperation(EXIT_ON_CLOSE);
	}

}
