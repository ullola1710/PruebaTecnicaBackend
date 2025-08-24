
package org.generation.util.banco;

import java.util.Date;

import org.generation.util.Imprimible;

/*
a) Propiedad `montoMinimo` que debe ser el monto mínimo en promedio que debe tener la cuenta para no cobrar por el manejo de cuenta.
        
b) Get y Set de la propiedad `montoMinimo`.

c) Método `getSaldo` que regresa el saldo de la cuenta.

d) Método `retiro` donde se evalúe si el saldo es suficiente para poder realizar el retiro  y actualizar el saldo, finalmente debe regresar el saldo de la cuenta.

e) Método `deposito`  donde se actualiza el saldo de la cuenta y finalmente debe regresar el saldo de la cuenta.

f) Método toString que llame al método de la clase `Cuenta` de la siguiente manera:

```java
public String toString() {
        return "Cuenta Débito [" + super.toString() + 
                ", Monto mínimo=" + montoMinimo + "]";
    }//toString
```

Por hacer: 
- Constructor con parametros de Cuenta.java + monto Minimo 
- Getters y setters
- Métodos getSaldo + para calculo de retiro y deposito 
- toString
 */


public class CuentaDebito extends Cuenta implements Imprimible{

    private double montoMinimo; 

    public CuentaDebito (double saldo, String numeroCliente, Date fechaApertura, String nombreCliente, double montoMinimo){
        super(saldo, numeroCliente, fechaApertura, nombreCliente);
        this.montoMinimo = montoMinimo;
    } // Constructor

    public CuentaDebito(double saldo, String nombreCliente, double montoMinimo){
        this(saldo, "0", new java.util.Date(), nombreCliente, montoMinimo);

    } // Constructor

    public double getMontoMinimo() {
        return montoMinimo;
    } // getMontoMinimo

    public void setMontoMinimo(double montoMinimo) {
        this.montoMinimo = montoMinimo;
    } // setMontoMinimo

    public double getSaldo(){
        return saldo;
    } // getSaldo

    public double retiro (double cantidad){
        if(cantidad > 0 && saldo >= cantidad){
            // saldo = saldo - cantidad; 
            saldo -= cantidad;
        } // if
        else{
            System.out.println("Operación on realizada");
        }
        return saldo; 
    }

    public double deposito(double cantidad){
        if(cantidad > 0 ){
            saldo += cantidad;
        } // if
        else{
            System.out.println("Operación on realizada");
        }
        return saldo; 
    }

    public String toString() {
        return "Cuenta Débito [" + super.toString() + 
                ", Monto mínimo=" + montoMinimo + "]";
    }//toString

    // @Override
    // public void imprimir() {
    //     System.out.println(this.toString());
    // }

}