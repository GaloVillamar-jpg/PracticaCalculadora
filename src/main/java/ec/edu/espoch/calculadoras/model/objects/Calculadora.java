/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.calculadoras.model.objects;

/**
 *
 * @author dviva
 */
public class Calculadora {

    private double Numero1;
    private double Numero2;

    public double getNumero1() {
        return Numero1;
    }

    public void setNumero1(double Numero1) {
        this.Numero1 = Numero1;
    }

    public double getNumero2() {
        return Numero2;
    }

    public void setNumero2(double Numero2) {
        this.Numero2 = Numero2;
    }

    public double sumar() {
        return Numero1 + Numero2;

    }
    
    public double resta() {
        return Numero1 - Numero2;

    }
    
    public double multiplicacion() {
        return Numero1 * Numero2;

    }
    
    public double divicion() {
        return Numero1 / Numero2;

    }

    
}
