/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema02_22;

/**
 *
 * @author SALASC
 */
public class Problema02_22 {

    /**
     * @param args the command line arguments
     */
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ESTACIÓN DE PAZ \"BUENA VÍA\"");
        System.out.println();

        // Datos del propietario
        System.out.print("Nombre del propietario: ");
        String nombre = sc.nextLine();
        System.out.print("Cédula del propietario: ");
        String cedula = sc.nextLine();
        System.out.print("Placa del vehículo: ");
        String placa = sc.nextLine();

        // Tipo de vehículo
        System.out.println();
        System.out.println("Tipos de vehículo:");
        System.out.println("1. Vehículo ligero particular");
        System.out.println("2. Vehículo grande particular");
        System.out.println("3. Taxi");
        System.out.println("4. Autobús urbano");
        System.out.print("Seleccione el tipo: ");
        int tipo = sc.nextInt();

        if (tipo < 1 || tipo > 4) {
            System.out.println("Tipo de vehículo no válido.");
            sc.close();
            return;
        }

        System.out.print("Avalúo (valor comercial) del vehículo: $");
        double avaluo = sc.nextDouble();

        if (avaluo < 0) {
            System.out.println("El avalúo no puede ser negativo.");
            sc.close();
            return;
        }

        // Tarifas según el tipo
        String descripcion;
        double porcentaje;
        double valorFijo;

        switch (tipo) {
            case 1:
                descripcion = "Vehículo ligero particular";
                porcentaje = 0.01;
                valorFijo = 2.00;
                break;
            case 2:
                descripcion = "Vehículo grande particular";
                porcentaje = 0.02;
                valorFijo = 2.50;
                break;
            case 3:
                descripcion = "Taxi";
                porcentaje = 0.04;
                valorFijo = 1.50;
                break;
            default:
                descripcion = "Autobús urbano";
                porcentaje = 0.05;
                valorFijo = 2.20;
                break;
        }

        // Cálculos
        double valorPorcentaje = avaluo * porcentaje / 100;
        double recargo = 0;
        if ((tipo == 1 || tipo == 2) && avaluo > 30000) {
            recargo = 1.50;
        }
        double total = valorPorcentaje + valorFijo + recargo;

        // Reporte
        System.out.println();
        System.out.println("=======================================");
        System.out.println("   ESTACIÓN DE PAZ \"BUENA VÍA\"");
        System.out.println("=======================================");
        System.out.println("DATOS DEL PROPIETARIO");
        System.out.println("Nombre: " + nombre);
        System.out.println("Cédula: " + cedula);
        System.out.println();
        System.out.println("DATOS DEL VEHÍCULO");
        System.out.println("Placa: " + placa);
        System.out.println("Tipo: " + tipo + " - " + descripcion);
        System.out.printf("Avalúo: $%.2f%n", avaluo);
        System.out.println();
        System.out.println("CÁLCULO DEL PEAJE");
        System.out.printf("Porcentaje del avalúo (%.2f%%): $%.2f%n", porcentaje, valorPorcentaje);
        System.out.printf("Valor fijo: $%.2f%n", valorFijo);
        System.out.printf("Recargo: $%.2f%n", recargo);
        System.out.println("---------------------------------------");
        System.out.printf("TOTAL A CANCELAR: $%.2f%n", total);

        sc.close();
    }
}
    

