package main;

import exercise1.Ejercicio1;
import exercise10.Ejercicio10;
import exercise2.Ejercicio2;
import exercise3.Ejercicio3;
import exercise4.Ejercicio4;
import exercise5.Ejercicio5;
import exercise6.Ejercicio6;
import exercise7.Ejercicio7;
import exercise8.Ejercicio8;
import exercise9.Ejercicio9;
import java.util.Scanner;

public class DS_Ejercitacion4_1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("\n=== Menú ===");
            for (int i = 1; i <= 10; i++) {
                System.out.println(i + ". Ejecutar ejercicio " + i);
            }
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            String entrada = scanner.nextLine().trim();
            
            System.out.println(" ");
            try {
                int opcion = Integer.parseInt(entrada);
                switch (opcion) {
                    case 1 ->
                        Ejercicio1.ejecutar();
                    case 2 ->
                        Ejercicio2.ejecutar();
                    case 3 ->
                        Ejercicio3.ejecutar();
                    case 4 ->
                        Ejercicio4.ejecutar();
                    case 5 ->
                        Ejercicio5.ejecutar();
                    case 6 ->
                        Ejercicio6.ejecutar();
                    case 7 ->
                        Ejercicio7.ejecutar();
                    case 8 ->
                        Ejercicio8.ejecutar();
                    case 9 ->
                        Ejercicio9.ejecutar();
                    case 10 ->
                        Ejercicio10.ejecutar();
                    case 0 ->
                        salir = true;
                    default ->
                        System.out.println("Opcion invalida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero valido.");
            }
        }
        scanner.close();
        System.out.println("Programa finalizado.");
    }
}
