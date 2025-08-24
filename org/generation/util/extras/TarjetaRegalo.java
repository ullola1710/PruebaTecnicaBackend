package org.generation.util.extras;

import java.util.Date;

import org.generation.util.Imprimible;
import org.generation.util.banco.Cuenta;

/*
Se necesita crear una clase TarjetaRegalo y hacer que la clase ReciboSaldo pueda imprimir el saldo de este tipo de cuenta con el mismo método Imprimir.
 */
public class TarjetaRegalo implements Imprimible{

    private int accountNumber;
    private double balance; 
    private String name;
    
    public TarjetaRegalo(int accountNumber, double balance, String name) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.name = name;
    } // Constructor

    public int getAccountNumber() {
        return accountNumber;
    } // getAccountNumber

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    } // setAccountNumber

    public double getBalance() {
        return balance;
    } // getBalance

    public void setBalance(double balance) {
        this.balance = balance;
    } // setBalance

    public String getName() {
        return name;
    } // getName

    public void setName(String name) {
        this.name = name;
    } // setName

    @Override
    public String toString() {
        return "TarjetaRegalo [accountNumber=" + accountNumber + ", balance=" + balance + ", name=" + name + "]";
    }

    @Override
    public int getNumeroCuenta() {
        return accountNumber;
    } //. getNumeroCuenta

    @Override
    public double getSaldo() {
        return balance;
    } // getSaldo

    // @Override
    // public void imprimir() {
    //     System.out.println("+=================================================");
    //     System.out.println("| Tarjeta regalo No. " + accountNumber);
    //     System.out.println("| Para " + name.toUpperCase());
    //     System.out.println("| " + new Date());
    //     System.out.println("| Saldo : " + balance);
    //     System.out.println("|                    ¡Felidades! :D ...");
    //     System.out.println("+=================================================");
    // }
    

}
