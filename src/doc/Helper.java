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
    public static int calcularConsonantes(String frase){
        int contador= 0;

        for (int i = 0; i < frase.length(); i++) {
            char caracter = frase.toLowerCase().charAt(i);
            if( caracter == 'b'||caracter == 'c'||caracter == 'd'||caracter == 'f'||caracter == 'g'||caracter == 'h'||caracter == 'j'
                    ||caracter == 'k'||caracter == 'p'||caracter == 'y'||caracter == 't'||caracter == 'r'||caracter == 'w'
                    ||caracter == 'q'||caracter == 'ñ'||caracter == 'v'||caracter == 'z'||caracter == 's'||caracter == 'l') {
                contador++;
            }
        }
        return contador;
    }


}
