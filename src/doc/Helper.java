package doc;

//import java.util.List;

public class Helper {

    public Helper() {
    }

    public static int obtenerNumeroCaracteresCadena(String frase) {
        return frase.replace(" ","").length();
    }

/*
    //metodos no usados por una mejor eficacia
    private static int obtenerNumeroVocalesCadena_1(String frase) {
        int contadorVocales = 0;
        for (int i = 0; i < frase.length(); i++) {
            char caracter = frase.toLowerCase().charAt(i);
            if (caracter == 'a' || caracter == 'e' || caracter == 'i' || caracter == 'o'
                    || caracter == 'i' || caracter == 'u' || caracter == 'á' ||
                    caracter == 'é' || caracter == 'í' || caracter == 'ó' || caracter == 'ú'
                    || caracter == 'ü')
                contadorVocales++;
        }
        return contadorVocales;
    }
    private static int obtenerNumeroVocalesCadena_2(String frase) {
        List<Character> vocales = List.of('a', 'e', 'i', 'o', 'u', 'á', 'é',
                'í', 'ó', 'ú', 'ü');
        int contadorVocales = 0;
        for (int i = 0; i < frase.length(); i++) {
            char caracter = frase.toLowerCase().charAt(i);
            if (vocales.contains(caracter))
                contadorVocales++;
        }
        return contadorVocales;
    }
*/

    public static int obtenerNumeroVocalesCadena_3(String frase) {
        int contadorVocales = 0;
        for (int i = 0; i < frase.length(); i++) {
            String caracter = frase.toLowerCase().charAt(i) + "";
            if (caracter.matches("[aeiouáéíóúü]"))
                contadorVocales++;
        }
        return contadorVocales;
    }
    //
    public static int obtenerNumeroconsonantes_1(String frase) {
        int contadorConsonantes = 0;
        for (int i = 0; i < frase.length(); i++) {
            String caracter = frase.toLowerCase().charAt(i) + "";
            if (caracter.matches("[qwrtypsdfghjklñzxcvbnm]"))
                contadorConsonantes++;
        }
        return contadorConsonantes;
    }



    public static int obtenerNumeroConsonantesCadena(String frase) {
        String fraseLimpia = frase.replaceAll("[\\W\\d_]", "");
        int nVocales = obtenerNumeroVocalesCadena_3(fraseLimpia);
        return fraseLimpia.length() - nVocales;
    }
    public static int obtenerPalabrasCadena(String frase) {
        return frase.split("\s+").length;
    }
    public static boolean contienePalabra(String frase, String palabra) {
        return frase.toLowerCase().contains(palabra.toLowerCase());
    }




}

