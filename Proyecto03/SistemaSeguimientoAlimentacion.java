import java.util.Scanner;
import java.util.Locale;

public class SistemaSeguimientoAlimentacion {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        int totalRealizadas = 0;
        int totalOmitidas = 0;

        int desayunos = 0;
        int almuerzos = 0;
        int cenas = 0;

        int frutasVerduras = 0;
        int cerealesTuberculos = 0;
        int carnesHuevosLegumbres = 0;
        int otrosAlimentos = 0;

        int diasCompletos = 0;

        // Se recorren los siete días de la semana.
        for (int dia = 1; dia <= 7; dia++) {
            int realizadasDia = 0;
            int omitidasDia = 0;

            System.out.println("\n========== DÍA " + dia + " ==========");

            // Se registran desayuno, almuerzo y cena.
            for (int comida = 1; comida <= 3; comida++) {
                String nombreComida;

                if (comida == 1) {
                    nombreComida = "Desayuno";
                } else if (comida == 2) {
                    nombreComida = "Almuerzo";
                } else {
                    nombreComida = "Cena";
                }

                System.out.println("\n¿Realizó el " + nombreComida + "?");
                System.out.println("1. Sí");
                System.out.println("2. No");
                System.out.print("Seleccione una opción: ");
                int opcion = sc.nextInt();

                while (opcion != 1 && opcion != 2) {
                    System.out.print("Opción no válida. Ingrese 1 o 2: ");
                    opcion = sc.nextInt();
                }

                if (opcion == 1) {
                    totalRealizadas++;
                    realizadasDia++;

                    if (comida == 1) {
                        desayunos++;
                    } else if (comida == 2) {
                        almuerzos++;
                    } else {
                        cenas++;
                    }

                    System.out.println("Tipo predominante de alimento:");
                    System.out.println("1. Frutas y verduras");
                    System.out.println("2. Cereales y tubérculos");
                    System.out.println("3. Carnes, huevos y legumbres");
                    System.out.println("4. Otros alimentos");
                    System.out.print("Seleccione el tipo: ");
                    int tipo = sc.nextInt();

                    while (tipo < 1 || tipo > 4) {
                        System.out.print("Tipo no válido. Ingrese un valor del 1 al 4: ");
                        tipo = sc.nextInt();
                    }

                    switch (tipo) {
                        case 1:
                            frutasVerduras++;
                            break;
                        case 2:
                            cerealesTuberculos++;
                            break;
                        case 3:
                            carnesHuevosLegumbres++;
                            break;
                        case 4:
                            otrosAlimentos++;
                            break;
                    }
                } else {
                    totalOmitidas++;
                    omitidasDia++;
                }
            }

            // Resumen de las comidas del día.
            System.out.println("\n------ RESUMEN DEL DÍA " + dia + " ------");
            System.out.println("Comidas realizadas: " + realizadasDia);
            System.out.println("Comidas omitidas: " + omitidasDia);

            if (realizadasDia == 3) {
                diasCompletos++;
            }
        }

        // Resultados generales de la semana.
        double promedioDiario = totalRealizadas / 7.0;
        double porcentaje = (totalRealizadas / 21.0) * 100;

        System.out.println("\n========== RESUMEN SEMANAL ==========");
        System.out.println("Total de comidas realizadas: " + totalRealizadas);
        System.out.println("Desayunos registrados: " + desayunos);
        System.out.println("Almuerzos registrados: " + almuerzos);
        System.out.println("Cenas registradas: " + cenas);
        System.out.println("Comidas omitidas: " + totalOmitidas);

        System.out.println("\nREGISTROS POR TIPO DE ALIMENTO");
        System.out.println("Frutas y verduras: " + frutasVerduras);
        System.out.println("Cereales y tubérculos: " + cerealesTuberculos);
        System.out.println("Carnes, huevos y legumbres: " + carnesHuevosLegumbres);
        System.out.println("Otros alimentos: " + otrosAlimentos);

        System.out.printf(Locale.US, "\nPromedio diario de comidas: %.2f%n", promedioDiario);
        System.out.printf(Locale.US, "Porcentaje de comidas realizadas: %.2f%%%n", porcentaje);
        System.out.println("Días con las tres comidas: " + diasCompletos);

        sc.close();
    }
}
