package com.example;

public class Main {
    public static void main(String[] args) {

        // ========================================================
        // EJERCICIO 1: PRUEBA DE CUENTA BANCARIA
        // ========================================================
        System.out.println("=== EJERCICIO 2: CUENTA BANCARIA ===");
        CuentaBancaria cuenta = new CuentaBancaria("Maria", 500);

        cuenta.depositar(200);
        System.out.println(cuenta.getSaldo()); // Debería imprimir 700.0

        cuenta.retirar(1000); // Debería imprimir "Fondos insuficientes"
        System.out.println();


        // ========================================================
        // EJERCICIO 2: PRUEBA DE ESTUDIANTE
        // ========================================================
        System.out.println("=== EJERCICIO 3: ESTUDIANTE ===");
        Estudiante e = new Estudiante("Pedro", 21, 2.5);
        e.mostrarInfo(); // Debería indicar REPROBADO

        System.out.println("\n--- Prueba Extra (Aprobado) ---");
        Estudiante e2 = new Estudiante("Maria", 20, 4.2);
        e2.mostrarInfo(); // Debería indicar APROBADO
        System.out.println();


        // ========================================================
        // EJERCICIO 3: PRUEBA DE LIBRO
        // ========================================================
        System.out.println("=== EJERCICIO 1: LIBRO ===");
        // Libro con constructor completo
        Libro libro1 = new Libro("Cien años de soledad", "Gabriel García Márquez", 496);
        libro1.mostrarDetalles();

        // Libro con constructor parcial (las páginas quedan en 0 automáticamente)
        Libro libro2 = new Libro("Don Quijote de la Mancha", "Miguel de Cervantes");
        libro2.mostrarDetalles();
    }
}
