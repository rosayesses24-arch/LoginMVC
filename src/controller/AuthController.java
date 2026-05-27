package controller;

import model.AuthModel;
import view.AuthView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AuthController {

    private AuthModel model;
    private AuthView view;

    public AuthController(AuthModel model, AuthView view) {
        this.model = model;
        this.view = view;

        this.view.addLoginListener(new LoginListener());
        this.view.addRegistroListener(new RegistroListener());
    }

    public void iniciar() {
        view.setVisible(true);
    }

    class LoginListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {

            String usuario = view.getUsuario();
            String password = view.getPassword();

           
            if (usuario.equals("admin") && password.equals("1234")) {
                view.setMensaje("Login exitoso");
            } else {
                view.setMensaje("Usuario o contraseña incorrectos");
            }
        }
        
    }
    class RegistroListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            view.mostrarRegistro();
        }
    }


}