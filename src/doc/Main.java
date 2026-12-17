package doc;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce una frase");
        String frase = scanner.nextLine();
        int nCaracteres = Helper.obtenerNumeroCaracteresCadena(frase);
        System.out.printf("El nº de caracteres de esa frase es: %d%n", nCaracteres);
        int nVocales = Helper.obtenerNumeroVocalesCadena_3(frase);
        System.out.printf("El nº de vocales de esa frase es: %d%n", nVocales);
        int nConsonantes = Helper.obtenerNumeroconsonantes_1(frase);
        System.out.printf("El nº de vocales de esa frase es: %d%n", nConsonantes);

    }
}