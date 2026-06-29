package ec.edu.espoch.calculadoras.model.access;

import ec.edu.espoch.calculadoras.model.objects.Calculadora;

public interface InterCalculadora {

    double sumar(Calculadora calculadora);

    double restar(Calculadora calculadora);

    double multiplicar(Calculadora calculadora);

    double dividir(Calculadora calculadora);

}