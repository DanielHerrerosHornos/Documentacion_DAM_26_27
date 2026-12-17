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
        int nConsonantes = Helper.obtenerNumeroConsonantesCadena(frase);
        System.out.printf("El nº de vocales de esa frase es: %d%n", nConsonantes);
        int nPalabras = Helper.obtenerPalabrasCadena(frase);
        System.out.printf("El nº de palabras de esa frase es: %d%n", nPalabras);
        System.out.println("Introduce palabra a buscar en la frase");
        String palabra = scanner.next();
        scanner.close();
        boolean contiene = Helper.contienePalabra(frase, palabra);
        String mensaje = contiene ? "Está la palabra" : "No está esa palabra";
        System.out.printf("La palabra %s ¿Está en la frase? %s%n", palabra, mensaje);

    }
}