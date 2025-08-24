package org.generation.util;

/*
#### 2. Crear la interfaz `Imprimible` que defina los métodos `getNumeroCuenta` y `getSaldo`.

#### 3. Implementa la interfaz `Imprimible` en `CuentaDebito`, `CuentaCredito` y `TarjetaRegalo`.

#### 4. Dentro de la clase `ReciboSaldo` cambia el tipo de dato del método `Imprimir` de `Cuenta` por `Imprimible`.

#### 5. Crea un objeto del tipo `TarjetaRegalo` en el `main` de la clase `SimulaBanco` e imprime el saldo mediante la clase `ReciboSaldo`.
 */
public interface Imprimible {
    // void imprimir();

    int getNumeroCuenta();
    double getSaldo();


} // interface Imprimible