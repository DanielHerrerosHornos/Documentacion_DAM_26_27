package doc;
import java.util.*;
public class Helper {

    public static int contarCaracteres(String frase){
        return frase.length();
    }
    public static int calcularVocales(String frase){
        int contador= 0;

        for (int i = 0; i < frase.length(); i++) {
            char caracter = frase.toLowerCase().charAt(i);
            if( caracter == 'a'||caracter == 'e'||caracter == 'i'||caracter == 'o'||caracter == 'u') {
                contador++;
            }
        }
        return contador;

        }

    }
