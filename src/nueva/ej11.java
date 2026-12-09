package nueva;

import java.util.Scanner;

public class ej11 {
    
    public static int numeroperfecto(int per) {
        int n = 1;
        int suma = 0;
        
        for (int i = 0; i < per; i++) {
            if(n % i == 0)
                suma += i;
        }
            return suma = per;

    }
    
    public static void main (String[] args) {
        final int max = 4;
        Scanner in = new Scanner(System.in);
        int contador = 0;
        int n = 2;
        
        while (contador < max){
            if (numeroperfecto(per)) {
                contador++;
                if (contador == max)
                    System.out.println(per);
                else
                    System.out.println(n + ", ");
            }
            n++;
        }
        
    }
    
}
