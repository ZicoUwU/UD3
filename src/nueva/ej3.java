package nueva;

import java.util.Scanner;


public class ej3 {
    
    private static boolean esTriangulo(int a, int b, int c) {
        return (a + b > c && a + c > b && b + c > a);
    }

    private static String getTipoTriangulo(int a, int b, int c) {
        if (a == b && a == c && b == c)
            return "Equilátero";
        else if (a != b && a != c && b != c)
            return "Escaleno";
        else
            return "Isósceles";
    }

    public static void main(String[] args) {

    Scanner in = new Scanner(System.in);

    System.out.print("Lado A:");
        int a = in.nextInt();
    System.out.print("Lado B:");
        int b = in.nextInt();
    System.out.print("Lado C:");
        int c = in.nextInt();

    if (esTriangulo(a, b, c))
        System.out.println(getTipoTriangulo(a, b, c));
    else
    System.out.println("No es un Triangulo ");
     
        
    }
    
}
