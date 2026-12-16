package Tema4.Ejercicio2;

import MiEntradaSalida.MiEntradaSalida;

import java.util.Scanner;

/**
 * Descripción de la clase.
 *
 * @author Carolina Ruiz Estévez
 * @version 1.0
 */
public class Cuenta {
    private double saldo;
    private double contReintegro;
    private double contIngreso;

    public Cuenta(double saldo){
        this.saldo = saldo;
        contIngreso = 0;
        contReintegro = 0;
    }
    public double retirarSaldo(){

        int cantidadRetirar = MiEntradaSalida.leerEntero("¿Cuánto desea retirar?");

        if(cantidadRetirar >= 1 && cantidadRetirar <= saldo){
             saldo= saldo -cantidadRetirar;
             contReintegro++;

        }


    }

}
