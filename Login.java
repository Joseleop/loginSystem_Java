package es.Studium.Login;

import java.awt.Button;
import java.awt.Color;
import java.awt.Dialog;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Label;
import java.awt.Panel;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Login extends WindowAdapter implements ActionListener
{
	//Componentes
	Frame window = new Frame("Login");

	Panel panelUser = new Panel();
	Panel panelPass = new Panel();
	Panel panelBtn = new Panel();

	Label lblUser = new Label("Usuario       ");
	TextField txtUser = new TextField("",10);

	Label lblPass = new Label("Contraseña");
	TextField txtPass = new TextField("",10);

	Button btnEnter = new Button("Entrar");
	Button btnClean = new Button("Limpiar");

	//final es una CONSTANTE
	final String user = "jose";
	final String pass = "12345";

	Dialog dialogError = new Dialog(window, "Error", true);
	Label lblError = new Label("Credenciales \n incorrectas");

	//Constructor
	public Login() {
		window.setLayout(new FlowLayout());
		window.addWindowListener(this);
		window.setSize(250,200);

		panelUser.add(lblUser);
		panelUser.add(txtUser);
		window.add(panelUser);

		panelPass.add(lblPass);
		txtPass.setEchoChar('*');
		panelPass.add(txtPass);
		window.add(panelPass);

		btnEnter.addActionListener(this);
		panelBtn.add(btnEnter);
		btnClean.addActionListener(this);
		panelBtn.add(btnClean);
		window.add(panelBtn);

		window.setResizable(false);
		window.setLocationRelativeTo(null);
		window.setVisible(true);

		dialogError.setLayout(new FlowLayout());
		dialogError.addWindowListener(this);
		dialogError.setSize(200,100);
		dialogError.setResizable(false);
		dialogError.setLocationRelativeTo(null);
	}

	public static void main(String[] args)
	{
		new Login();
	}

	public void showWindow() {
		window.setVisible(true);
	}
	@Override
	public void windowClosing(WindowEvent e)
	{
		if(dialogError.isActive()) {
			dialogError.setVisible(false);
		}
		else {
			System.exit(0);
		}
	}

	@Override
	public void actionPerformed(ActionEvent e)
	{
		if(e.getSource().equals(btnEnter)) {			
			if(txtUser.getText().equals(user) && txtPass.getText().equals(pass)) {
				txtPass.setText("");
				window.setVisible(false);
				new Main(window);	
			}
			else {
				dialogError.setBackground(Color.RED);
				dialogError.add(lblError);
				dialogError.setVisible(true);
			}
		}
		else if (e.getSource().equals(btnClean)) {
			txtUser.setText("");
			txtPass.setText("");
			txtUser.requestFocus();
		}
	}
}
