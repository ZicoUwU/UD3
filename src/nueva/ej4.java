
package nueva;

import java.util.Scanner;


public class ej4 {
    
    public static boolean esVocal(char letra) {
        
        char letramain = Character.toLowerCase(letra);
        
        switch (letramain) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':   
                return true;
            default:
                return false;
        }
    }
    
    public static void main(String [] args){
        
        Scanner in = new Scanner(System.in);
        
        System.out.println("Introduce carácter: ");
        char letra = in.next().charAt(0);
        
        if((letra < 'a' || letra > 'z') && (letra < 'A' || letra > 'Z'))
            System.out.println("debes introducir una letra");
            System.exit(0);
        
        if (esVocal(letra))
            System.out.println("Es vocal");
        else
            System.out.println("es consonante");
    }
     public static void por(String texto) {
         
    }

}
