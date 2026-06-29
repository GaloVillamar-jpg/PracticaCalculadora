package ec.edu.espoch.calculadoras.controller.model;

import ec.edu.espoch.calculadoras.controller.interfaces.ControllerInter;
import ec.edu.espoch.calculadoras.model.access.InterCalculadora;
import ec.edu.espoch.calculadoras.model.data.Calculadoras;
import ec.edu.espoch.calculadoras.model.objects.Calculadora;

public class ControllerModel {

    private Calculadora calculadora;
    private ControllerInter controllerInterface;
    private InterCalculadora metodosCalcu;

    public ControllerModel(ControllerInter controllerInterface) {
        this.controllerInterface = controllerInterface;
        this.calculadora = new Calculadora();
        this.metodosCalcu = new Calculadoras();
    }

    public void sumar() {
        try {
            leerDatos();
            double resultado = metodosCalcu.sumar(calculadora);
            controllerInterface.mostrar(resultado);
        } catch (Exception e) {
            controllerInterface.mostrarerror();
        }
    }

    public void restar() {
        try {
            leerDatos();
            double resultado = metodosCalcu.restar(calculadora);
            controllerInterface.mostrar(resultado);
        } catch (Exception e) {
            controllerInterface.mostrarerror();
        }
    }

    public void multiplicar() {
        try {
            leerDatos();
            double resultado = metodosCalcu.multiplicar(calculadora);
            controllerInterface.mostrar(resultado);
        } catch (Exception e) {
            controllerInterface.mostrarerror();
        }
    }

    public void dividir() {
        try {
            leerDatos();

            if (calculadora.getNumero2() == 0) {
                controllerInterface.mostrarerror();
                return;
            }

            double resultado = metodosCalcu.dividir(calculadora);
            controllerInterface.mostrar(resultado);

        } catch (Exception e) {
            controllerInterface.mostrarerror();
        }
    }

    private void leerDatos() {
        double numero1 = Double.parseDouble(controllerInterface.getNumero1());
        double numero2 = Double.parseDouble(controllerInterface.getNumero2());

        calculadora.setNumero1(numero1);
        calculadora.setNumero2(numero2);
    }
}