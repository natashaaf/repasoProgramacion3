import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //1. Se pedirán 2 números por teclado. Se pedirá que se imprima por pantalla todos
        //aquellos números que estén entre ambos. Esto se repetirá indefinidamente
        //hasta que los 2 números sean iguales, que en ese caso el programa finalizará.
        //a. Realizar el programa en Pseudocódigo
        //b. Realizar el diagrama de flujo
        //c. Realizar el programa en Java

        Scanner sc = new Scanner(System.in);

        int numberUsers;
        int numberUsers2;

        do {
            System.out.println("Ingresa el primer numero: ");
            numberUsers = sc.nextInt();
            System.out.println("Ingresa el segundo numero: ");
            numberUsers2 = sc.nextInt();

            if (numberUsers != numberUsers2) { // Solo imprimir si son distintos
                if (numberUsers < numberUsers2) {
                    for (int i = numberUsers + 1; i < numberUsers2; i++) {
                        System.out.println(i);
                    }
                } else {
                    for (int i = numberUsers - 1; i > numberUsers2; i--) {
                        System.out.println(i);
                    }
                }
            }

        } while (numberUsers != numberUsers2);
        System.out.println("Los números son iguales.");
    }
}
