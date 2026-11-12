/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema_03;

/**
 *
 * @author SALASC
 */
public class Problema_03 {

     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US); // permite ingresar decimales con punto

        System.out.println("CÁLCULO DE NUEVO SALARIO");
        System.out.println();

        // Datos del empleado
        System.out.print("Nombre del empleado: ");
        String nombre = sc.nextLine();

        System.out.println();
        System.out.println("Tipos de empleado:");
        System.out.println("1 -> 5% de incremento");
        System.out.println("2 -> 7% de incremento");
        System.out.println("3 -> 9% de incremento");
        System.out.println("4 -> 12% de incremento");
        System.out.println("5 o cualquier otro -> 15% de incremento");
        System.out.print("Tipo de empleado: ");
        int tipo = sc.nextInt();

        System.out.print("Años de servicio: ");
        int anios = sc.nextInt();

        System.out.print("Salario actual: $");
        double salario = sc.nextDouble();

        // Validaciones
        if (anios < 0) {
            System.out.println("Los años de servicio no pueden ser negativos.");
            sc.close();
            return;
        }
        if (salario < 0) {
            System.out.println("El salario no puede ser negativo.");
            sc.close();
            return;
        }

        // Porcentaje de incremento según el tipo
        double porcentaje;
        switch (tipo) {
            case 1:
                porcentaje = 5;
                break;
            case 2:
                porcentaje = 7;
                break;
            case 3:
                porcentaje = 9;
                break;
            case 4:
                porcentaje = 12;
                break;
            default:
                porcentaje = 15;
                break;
        }

        // Bonificación por antigüedad
        double bonificacion;
        if (anios < 2) {
            bonificacion = 0.00;
        } else if (anios < 5) {
            bonificacion = 30.00;
        } else if (anios < 10) {
            bonificacion = 60.00;
        } else {
            bonificacion = 100.00;
        }

        // Cálculos
        double incremento = salario * porcentaje / 100;
        double nuevoSalario = salario + incremento + bonificacion;

        // Reporte
        System.out.println();
        System.out.println("=======================================");
        System.out.println("      REPORTE DE NUEVO SALARIO");
        System.out.println("=======================================");
        System.out.println("Empleado: " + nombre);
        System.out.println("Tipo de empleado: " + tipo);
        System.out.println("Años de servicio: " + anios);
        System.out.println();
        System.out.printf(Locale.US, "Salario actual: $%.2f%n", salario);
        System.out.printf(Locale.US, "Incremento (%.0f%%): $%.2f%n", porcentaje, incremento);
        System.out.printf(Locale.US, "Bonificación por antigüedad: $%.2f%n", bonificacion);
        System.out.println("---------------------------------------");
        System.out.printf(Locale.US, "NUEVO SALARIO: $%.2f%n", nuevoSalario);

        sc.close();
    }
}