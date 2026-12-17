/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete02;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejercicio06 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        String[] cafes = {"Café tradicional", "Café francés",
            "Café alemán"};

        double[] precios = {1.5, 2.1, 2.3};
        int opcion;
        int tazas;
        double subtotal;
        double total = 0;

        String reporte = "";

        do {

            System.out.println("\nMENÚ DE CAFÉS");

            for (int i = 0; i < cafes.length; i++) {
                System.out.printf("%d. %s - $%.2f\n",
                        i + 1, cafes[i], precios[i]);
            }

            System.out.println("0. Finalizar compra");
            System.out.print("Seleccione un café: ");
            opcion = entrada.nextInt();

            if (opcion >= 1 && opcion <= 3) {

                System.out.print("Ingrese el número de tazas: ");
                tazas = entrada.nextInt();

                if (tazas > 0) {

                    subtotal = precios[opcion - 1] * tazas;

                    total = total + subtotal;

                    reporte = String.format(
                            "%s%s (%d t), valor a cancelar $%.2f\n",
                            reporte, cafes[opcion - 1], tazas, subtotal);

                } else {
                    System.out.println("Cantidad no válida");
                }

            } else if (opcion != 0) {
                System.out.println("Opción no válida");
            }

        } while (opcion != 0);

        System.out.printf("\nEl usuario ha comprado:\n%s\n"
                + "Total a pagar: $%.2f\n", reporte, total);
    }
}
