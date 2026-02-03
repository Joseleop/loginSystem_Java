package es.Studium.Login;

import java.awt.Button;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Main extends WindowAdapter implements ActionListener
{
	//Componentes
	Frame window = new Frame("Main");
	Frame ventana;
	Button btnLogOut = new Button("Log out");

	//Constructor
	public Main(Frame window2) {
		ventana = window2;
		window.setLayout(new FlowLayout());
		window.addWindowListener(this);
		window.setSize(500,400);
		
		btnLogOut.addActionListener(this);
		window.add(btnLogOut);

		window.setResizable(false);
		window.setLocationRelativeTo(null);
		window.setVisible(true);
	}

	public static void main(String[] args)
	{
		//new Main();

	}
	@Override
	public void actionPerformed(ActionEvent e)
	{
		if(e.getSource().equals(btnLogOut)) {
			ventana.setVisible(true);
			window.dispose();
		}
	}

	@Override
	public void windowClosing(WindowEvent e)
	{
		System.exit(0);
		//window.dispose();
	}
}
