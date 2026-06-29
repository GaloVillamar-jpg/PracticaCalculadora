package ec.edu.espoch.calculadoras.controller.interfaces;

import ec.edu.espoch.calculadoras.controller.model.ControllerModel;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ControllerInter {

    private ControllerModel controllerModel;

    @FXML
    private TextField txtNumeroUno;

    @FXML
    private TextField txtNumeroDos;

    @FXML
    private Label lblResultado;

    @FXML
    private void initialize() {
        controllerModel = new ControllerModel(this);
    }

    @FXML
    private void sumarNumeros() {
        controllerModel.sumar();
    }

    @FXML
    private void restarNumeros() {
        controllerModel.restar();
    }

    @FXML
    private void multiplicarNumeros() {
        controllerModel.multiplicar();
    }

    @FXML
    private void dividirNumeros() {
        controllerModel.dividir();
    }

    public String getNumero1() {
        return txtNumeroUno.getText();
    }

    public String getNumero2() {
        return txtNumeroDos.getText();
    }

    public void mostrar(double resultado) {
        lblResultado.setText("Resultado: " + resultado);
    }

    public void mostrarerror() {
        lblResultado.setText("Error de datos");
    }
}