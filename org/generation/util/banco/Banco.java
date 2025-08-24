package org.generation.util.banco;

import java.util.*;

/*
Crear una clase que represente al banco (Banco) que permita administrar diferentes tipos de cuentas mediante métodos para agregar, acceder, modificar y cancelar cuentas.

Debe tener la posibilidad de generar un reporte que muestre cuanto dinero tiene el banco en todas sus cuentas de débito, y a cuanto asciende la deuda de todas las cuentas de crédito.
 */
public class Banco {
    private HashMap<Integer, Cuenta> cuentas = new HashMap<>();

    // métodos para agregar, acceder, modificar y cancelar cuentas
    public void agregar(Cuenta cuenta) throws Exception{
        if(cuenta == null){
            throw new Exception("Cuenta rechazada");
        } // if
        cuentas.put(cuenta.getNumeroCuenta(), cuenta);
    } // agregar

    public Cuenta acceder(int numeroCuenta){
        return cuentas.get(numeroCuenta);
    } // Cuenta acceder

    public boolean modificar (Cuenta cuentaModificada){
        if(cuentaModificada == null){
            return false;
        } // if(cuentaModificada == null)
        else{
            int numero = cuentaModificada.getNumeroCuenta();
            if(!cuentas.containsKey(numero)){
                return false;
            } // if !containsKey
            else{
                cuentas.put(numero, cuentaModificada);
                return true;
            }// else 
        } // else 
    } // modificar

    public boolean cancelar(int numeroCuenta){
        return cuentas.remove(numeroCuenta) != null;
    } // cancelar


    // Generar reporte - suma de debito y suma de crédito
    public double totalDebito(){
        double total = 0; 
        for (Cuenta c : cuentas.values()){
            if(c instanceof CuentaDebito){
                total += c.saldo;
            } // if - instanceof
        } // for
        return total;
    } // totalDebito

    public double totalCredito(){
        double total = 0; 
        for (Cuenta c : cuentas.values()){
            if(c instanceof CuentaCredito){
                total += c.saldo;
            } // if - instanceof
        } // for
        return total;
    } // totalCredito

    // Reporte
    public void reporteFinal(){
        System.out.println("+=================================================");
        System.out.println("+                Reporte del banco                ");
        System.out.println("+=================================================");
        System.out.println("Total en cuentas de débito: " + totalDebito());
        System.out.println("Total en cuentas de crédito: " + totalCredito());
        System.out.println("|                    Gracias :D ...");
        System.out.println("+=================================================");
    } // reporteFinal
} // class Banco
