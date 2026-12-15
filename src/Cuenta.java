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
    System.out.println("¿Qué cantidad quiere retirar?");

    }

}
