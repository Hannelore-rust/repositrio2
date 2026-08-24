package com.example;

public class CuentaBancaria {
    // Atributos privados (Encapsulamiento)
    private String titular;
    private double saldo;

    // Constructor que recibe titular y saldoInicial
    public CuentaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    // Getter y Setter para Titular
    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    // Getter para Saldo (No tiene Setter público)
    public double getSaldo() {
        return saldo;
    }

    // Método depositar
    public void depositar(double cantidad) {
        if (cantidad > 0) {
            this.saldo += cantidad;
        }
    }

    // Método retirar con validación de fondos suficientes
    public void retirar(double cantidad) {
        if (cantidad <= this.saldo) {
            this.saldo -= cantidad;
        } else {
            System.out.println("Fondos insuficientes");
        }
    }
}
