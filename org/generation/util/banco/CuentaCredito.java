package org.generation.util.banco;

import java.util.Date;

import org.generation.util.Imprimible;

/*
a) `limite` que es el límite de crédito con el que se cuenta.

b) `tasa` que es la tasa de interés que se cobra si no se paga .

c) `fechaCorte` que es la fecha de corte de la cuenta de crédito.

d) `fechaLimitePago` que es la fecha que se tiene para pagar antes de cobrar intereses.

e) Getters y Setters de las propiedades `tasa`, `limite`, `fechaCorte`.

f) Método `getSaldo` que regresa el saldo de la cuenta y cobra una comisión de $3 pesos por cada solicitud de saldo (esta comisión se ve reflejada en el saldo actual).

g) Método `retiro` donde se evalúe si el límite menos el saldo actual es suficiente para poder realizar el retiro, de no ser así debe cobrarse una comisión de $5, si se puede realizar el retiro se aumenta al saldo y se cobra una comisión del 5 % (del total del retiro)  y en los dos casos actualiza el saldo, finalmente debe regresar el saldo de la cuenta.

h) Método `deposito` donde se actualiza el saldo de la cuenta y finalmente debe regresar el saldo de la cuenta.

i) Método toString que llame al método de la clase `Cuenta` de la siguiente manera:

```java
    public String toString() {
        return "Cuenta Crédito [" + super.toString() +
                " Tasa=" + getTasa() + "%, Límite="
                + getLimite() + "]";
    }//toString

```

Por hacer: 
- Constructor con parametros de Cuenta.java + limite, tasa, fechaCorte y fechaLimitePago
- Getters y setters (limite, tasa, fechaCorte)
- Métodos getSaldo + para calculo de retiro y deposito:
        1) get Saldo - return saldo + 3 -> foreach
        2) retiro - !(limite - saldoActual) -> +5 MXN // retiro si -> +5% comisión - return saldo
        3) deposito - cantidad depositada + saldo
- toString
 */
public class CuentaCredito extends Cuenta implements Imprimible{

    private double limite;
    private float tasa;
    private Date fechaCorte;
    private Date fechaLimitePago;

    public CuentaCredito(double saldo, String numeroCliente, Date fechaApertura,
            String nombreCliente, double limite, float tasa, Date fechaLimitePago, Date fechaCorte) {
        super(saldo, numeroCliente, fechaApertura, nombreCliente);
        this.limite = limite;
        this.tasa = tasa;
        this.fechaCorte = fechaCorte;
        this.fechaLimitePago = fechaLimitePago;
    } // Constructor

    // public CuentaCredito(int i, String string, Date time, Date time2, float f, double d, String string2) {
    //     //TODO Auto-generated constructor stub
    // }

    public double getLimite() {
        return limite;
    } // getLimite

    public void setLimite(double limite) {
        this.limite = limite;
    } // setLimite

    public float getTasa() {
        return tasa;
    } // getTasa

    public void setTasa(float tasa) {
        this.tasa = tasa;
    } // setTasa

    public Date getFechaCorte() {
        return fechaCorte;
    } // getFechaCorte

    public void setFechaCorte(Date fechaCorte) {
        this.fechaCorte = fechaCorte;
    } // setFechaCorte

    public Date getFechaLimitePago() {
        return fechaLimitePago;
    } // getFechaLimitePago

    public void setFechaLimitePago(Date fechaLimitePago) {
        this.fechaLimitePago = fechaLimitePago;
    } // setFechaLimitePago

    public double getSaldo() {
        saldo -= 3;
        return saldo;
    } // getSaldo-3

    public double retiro(double cantidad){
        if(cantidad <= 0){
            System.out.println("Operación on realizada");
            return saldo;
        } // if(cantidad <= 0)

        if(limite - saldo >= cantidad){
            // + 5%
            double comision = cantidad *0.05;
            saldo += cantidad + comision;
        } //if(limite - saldo >= cantidad)
        else{
            saldo += 5; 
            System.out.println("Se cobra una comisión del 5%");
        } // else

        return saldo;
    }

    public double deposito(double cantidad){
        if(cantidad > 0){
            saldo -= cantidad;
            if(saldo < 0) {
                saldo = 0;
            }
        } // if(cantidad > 0)
        else{
            System.out.println("Operación no realizada");
        }
        return saldo;
    }

    public String toString() {
        return "Cuenta Crédito [" + super.toString() +
                " Tasa=" + getTasa() + "%, Límite="
                + getLimite() + "]";
    }// toString

    // @Override
    // public void imprimir() {
    //     System.out.println(this.toString());
    // }


} // class CuentaCredito
