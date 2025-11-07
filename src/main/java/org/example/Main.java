package org.example;

import java.util.Scanner;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int ejercicio2;

        System.out.println("Dame el ejercicio a ejecutar: ");
        ejercicio2 = sc.nextInt();

        do {

            switch (ejercicio2) {

                case (2):

                    Random rnd = new Random();
                    int numsecreto = rnd.nextInt(100) + 1;
                    int intentos = 0;
                    int numero = -1;

                    while (intentos < 8 && numero != numsecreto) {

                        System.out.println("mete numero:");
                        numero = sc.nextInt();
                        intentos++;

                        if (numero > numsecreto) {
                            System.out.println("es menor");
                        }

                        if (numero < numsecreto) {
                            System.out.println("es mayor");
                        }

                        if (numero == numsecreto) {
                            System.out.println("¡Felicidades!");
                            System.out.println("intentos usados: " + intentos);
                        }
                    }

                    if (numero != numsecreto) {
                        System.out.println("No adivinaste");
                        System.out.println("Numero era: " + numsecreto);
                    }

                    break;

                default:
                    System.out.println("ejercicio no valido, pulsa 0 para salir");
            }

        } while (ejercicio2 != 0);
    }
}
