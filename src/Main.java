import java.util.Scanner;

//import static jdk.internal.icu.text.UTF16.charAt;

//public class Main {
//    public static void main(String[] args) {
//        //1. Se pedirán 2 números por teclado. Se pedirá que se imprima por pantalla todos
//        //aquellos números que estén entre ambos. Esto se repetirá indefinidamente
//        //hasta que los 2 números sean iguales, que en ese caso el programa finalizará.
//        //a. Realizar el programa en Pseudocódigo
//        //b. Realizar el diagrama de flujo
//        //c. Realizar el programa en Java

//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Numero 1: ");
//        int n1 = sc.nextInt();
//        System.out.println("Numero 2: ");
//        int n2 = sc.nextInt();
//
//        for (int i = n1; i < n2; i++) {
//            if (n1 < n2) {
//                for (int j = n1; j < n2; j++) {
//
//                }
//                System.out.println(i);
//            }
//        }
//
//    }
//}


//
//        Scanner sc = new Scanner(System.in);
//
//        int numberUsers;
//        int numberUsers2;
//
//        do {
//            System.out.println("Ingresa el primer numero: ");
//            numberUsers = sc.nextInt();
//            System.out.println("Ingresa el segundo numero: ");
//            numberUsers2 = sc.nextInt();
//
//            if (numberUsers != numberUsers2) { // Solo imprimir si son distintos
//                if (numberUsers < numberUsers2) {
//                    for (int i = numberUsers + 1; i < numberUsers2; i++) {
//                        System.out.println(i);
//                    }
//                } else {
//                    for (int i = numberUsers - 1; i > numberUsers2; i--) {
//                        System.out.println(i);
//                    }
//                }
//            }
//
//        } while (numberUsers != numberUsers2);
//        System.out.println("Los números son iguales.");
//    }
//}

//Modifica el programa anterior para que solo se impriman por pantalla los
//números impares.

//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        int numberUsers;
//        int numberUsers2;
//
//        do {
//            System.out.println("Ingresa el primer numero: ");
//            numberUsers = sc.nextInt();
//            System.out.println("Ingresa el segundo numero: ");
//            numberUsers2 = sc.nextInt();
//
//            if (numberUsers != numberUsers2) { // Solo imprimir si son distintos
//                if (numberUsers < numberUsers2) {
//                    for (int i = numberUsers + 1; i < numberUsers2; i++) {
//                        if (i % 2 == 1){
//                            System.out.println(i);
//                        }
//                    }
//                } else {
//                    for (int i = numberUsers - 1; i > numberUsers2; i--) {
//                        if (i % 2 == 1) {
//                            System.out.println(i);
//                        }
//                    }
//                }
//
//            }
//        } while (numberUsers != numberUsers2);
//        System.out.println("Los números son iguales.");
//    }
//}

//3. Modifica el programa anterior haciendo que al finalizar el programa imprima
//por pantalla la cantidad de números pares que se han impreso por pantalla
//durante el tiempo que duró el programa hasta que se han escrito 2 números
//iguales.
//public class Main {
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//
//        int numberUsers;
//        int numberUsers2;
//        int contador = 0;
//
//        do {
//            System.out.println("Ingresa el primer numero: ");
//            numberUsers = sc.nextInt();
//            System.out.println("Ingresa el segundo numero: ");
//            numberUsers2 = sc.nextInt();
//
//
//            if (numberUsers != numberUsers2) { // Solo imprimir si son distintos
//                if (numberUsers < numberUsers2) {
//
//                    for (int i = numberUsers + 1; i < numberUsers2; i++) {
//                        if (i % 2 == 0) {
//                            System.out.println(i);
//                            contador++;
//                        }
//                    }
//                } else {
//                    for (int i = numberUsers - 1; i > numberUsers2; i--) {
//                        if (i % 2 == 0) {
//                            System.out.println(i);
//                            contador++;
//                        }
//                    }
//                }
//
//            }
//        } while (numberUsers != numberUsers2);
//        System.out.println("Números de pares impreso: " + contador);
//    }
//}

//public class Main {
//    public static void main(String[] args) {
//        //Crea una aplicación que dados 5 números por teclado los vaya sumando hasta
//        //que el valor sea mayor que 3000. Cuando finalice se quiere saber cuántas
//        //iteraciones tuvo que hacer
//
//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Número 1:");
//        int number1 = sc.nextInt();
//
//        System.out.println("Numero 2:");
//        int number2 = sc.nextInt();
//
//        System.out.println("Numero 3:");
//        int number3 = sc.nextInt();
//
//        System.out.println("Numero 4:");
//        int number4 = sc.nextInt();
//
//        System.out.println("Numero 5:");
//        int number5 = sc.nextInt();
//
//        double suma = 0;
//        int contador = 0;
//
//        while (suma < 3000) {
//
//            suma += number1;
//            contador++;
//
//            suma += number2;
//            contador++;
//
//            suma += number3;
//            contador++;
//
//            suma += number4;
//            contador++;
//
//            suma += number5;
//            contador++;
//        }
//        System.out.println("Resultado: " + suma + " Interacciones: " + contador);
//    }
//}

//Una empresa necesita una aplicación para validar DNI. El programa deberá de
//pedir DNIs en la clase main hasta que escribamos un 0 para salir. Debemos
//hacer otra clase que se llame ValidadorDni que llamando a una función de su
//clase “validar()” nos devuelva un Boolean. Los DNI cumplan el patrón descrito
//por la administración
//a. Longitud de 9 caracteres.
//b. Los caracteres de 1 al 8 deben de ser números, el noveno será letra.
//c. No son válidos los siguientes DNI: 00000000T, 00000001R, 99999999R.
//d. La letra se calcula dividiendo los 8 dígitos entre 23. El resultado del resto
//de esa división determina la letra según la siguiente tabla.

//public class Main {
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//        String DNI = null;
//
//        do {
//            if (!DNI.equals("0")) {
//                boolean ValidadorDni = validateDNI(DNI); // usamos o retorno
//
//                if (ValidadorDni) {
//                    System.out.println("DNI válido");
//                } else {
//                    System.out.println("DNI inválido.");
//                }
//            }
//        } while (!DNI.equals("0")); // enquanto for diferente de "0"
//    }
//
//    public static boolean validateDNI(String validar) {
//
//        String documentoValido;
//        int sumaNumeros = 0;
//
//            if (validar.length() != 9) {
//                return false;
//            }
//
//            for (int j = 0; j < 9; j++) {
//                return
//
//            }
//            validar.charAt(i) == '0') {}
//                sumaNumeros += validar.length();
//                letra = sumaNumeros / 23;
//                documentoValido = validar.length() + letra;
//            }
//            if (documentoValido = !"00000000T" && documentoValido = !"00000001R" && 99999999 R.)
//
//        }
//    }
//}

//Una empresa necesita una aplicación para validar DNI. El programa deberá de
//pedir DNIs en la clase main hasta que escribamos un 0 para salir. Debemos
//hacer otra clase que se llame ValidadorDni que llamando a una función de su
//clase “validar()” nos devuelva un Boolean. Los DNI cumplan el patrón descrito
//por la administración
//a. Longitud de 9 caracteres.
//b. Los caracteres de 1 al 8 deben de ser números, el noveno será letra.
//c. No son válidos los siguientes DNI: 00000000T, 00000001R, 99999999R.
//d. La letra se calcula dividiendo los 8 dígitos entre 23. El resultado del resto
//de esa división determina la letra según la siguiente tabla.

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("");
        validadorDNI("12345678N");
    }

    public static boolean validadorDNI(String dni) {

        String[] letras = {"T, R, W, A, G, M, Y, F, P, D, X, B, N, J, Z, S, Q, V, H, L, C, K, E"};

        char letra = dni.charAt(8);

        if (dni.equals("00000000T") || dni.equals("00000001R") || dni.equals("99999999R")) return false;

        if (dni.length() != 9) return false;
        int numero = Integer.parseInt(dni.substring(0, 8));
        char letraCorrecta= letras.charAt(numeros % 23);
        return letraCorrecta == letra;

        }
}






//        for (int i = 0; i < dni.length() - 1; i++) {
//            char letra = dni.charAt(i);
//
//            if (dni.charAt(i) == 9) {
//                System.out.println(dni.charAt(i));
//            }
//            if (!Character.isLetter(letra)) ;
//            return false;
//
//
//        }
//        return false;

//        try {
//            if (!numero) {
//                return false;
//            }
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//        if (!letra) {
//            return false;
//        }
//
//        System.out.println(numero);
//        System.out.println(letra);

//            try {
//                System.out.println(dni.charAt(i));
//            } catch (ArrayIndexOutOfBoundsException e) {
//                return false;
//            }
//
//        }

//        return false;

