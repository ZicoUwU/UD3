package nueva;

import java.util.Scanner;

public class ej8 {

    public static int getNumeroDigitos(int n) {
        if (n == 0) {
            return 1;
        }

        int contador = 0;

        while (n != 0) {
            contador++;
            n /= 10;
        }
        return contador;

    }

    private static int invertir(int n) {
        int invertido = 0;

        while (n != 0) {
            invertido *= 10;
            invertido += n % 10;
            n /= 10;
        }
        return invertido;

    }

    private static boolean todosdigitosImpares(int n) {
        int unidades;
        while (n != 0) {
            unidades = n % 10;
            if (unidades % 2 == 0) {
                return false;
            }
            n /= 10;
        }
        return true;
    }

    private static boolean esReversible(int n) {
        int invertido = invertir(n);

        if (getNumeroDigitos(n) != getNumeroDigitos(invertido)) {
            return false;
        }

        int suma = n + invertido;

        return (todosdigitosImpares(suma));
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Cuántos números reversibles: ");
        int max = in.nextInt();
        int n = 1;

        while (max > 0) {
            if (esReversible(n)) {
                max--;
                System.out.println(n);
            }
            n++;
        }
    }
}
