/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema01;

import java.util.Scanner;

public class Problema01 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("OPERACIONES ARITMÉTICAS");
        System.out.println();

        // Menú de operaciones
        System.out.println("Seleccione una operación:");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. División");
        System.out.println("5. Módulo (residuo de la división)");
        System.out.println("6. Potencia");
        System.out.print("Opción: ");
        int opcion = sc.nextInt();

        if (opcion < 1 || opcion > 6) {
            System.out.println("Opción no válida.");
            sc.close();
            return;
        }

        // Ingreso de datos
        System.out.print("Primer número: ");
        double num1 = sc.nextDouble();
        System.out.print("Segundo número: ");
        double num2 = sc.nextDouble();
        System.out.println();

        // Restricción: el primer número debe ser mayor que el segundo
        if (num1 <= num2) {
            System.out.println("No es posible realizar la operación solicitada:");
            System.out.println("el primer número debe ser mayor que el segundo.");
            sc.close();
            return;
        }

        String nombreOperacion;
        double resultado;

        switch (opcion) {
            case 1:
                nombreOperacion = "Suma";
                resultado = num1 + num2;
                break;
            case 2:
                nombreOperacion = "Resta";
                resultado = num1 - num2;
                break;
            case 3:
                nombreOperacion = "Multiplicación";
                resultado = num1 * num2;
                break;
            case 4:
                nombreOperacion = "División";
                if (num2 == 0) {
                    System.out.println("No es posible dividir para cero.");
                    sc.close();
                    return;
                }
                resultado = num1 / num2;
                break;
            case 5:
                nombreOperacion = "Módulo";
                if (num2 == 0) {
                    System.out.println("No es posible calcular el módulo con cero.");
                    sc.close();
                    return;
                }
                resultado = num1 % num2;
                break;
            default:
                nombreOperacion = "Potencia";
                resultado = Math.pow(num1, num2);
                break;
        }

        // Reporte
        System.out.println("OPERACIONES ARITMÉTICAS");
        System.out.println();
        System.out.println("Primer número: " + formatear(num1));
        System.out.println("Segundo número: " + formatear(num2));
        System.out.println("Operación seleccionada: " + nombreOperacion);
        System.out.println();
        System.out.println("Resultado: " + formatear(resultado));

        sc.close();
    }

    // Muestra los números enteros sin ".0" (10.0 -> 10)
    private static String formatear(double valor) {
        if (valor == (long) valor) {
            return String.valueOf((long) valor);
        }
        return String.valueOf(valor);
    }
}
