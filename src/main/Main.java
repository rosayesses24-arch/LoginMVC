package main;

import model.AuthModel;
import view.AuthView;
import controller.AuthController;

public class Main {
    public static void main(String[] args) {

        AuthModel model = new AuthModel();
        AuthView view = new AuthView();
        AuthController controller = new AuthController(model, view);

        controller.iniciar();
    }
}
