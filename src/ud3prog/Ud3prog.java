package ud3prog;

import java.util.Scanner;

public class Ud3prog {

    private static Scanner in = new Scanner(System.in);

    private static void solve() {

        int anho;
        int obras;
        int anhoObra;
        int anhoPrimeraObra;
        int contador;
        String nombreObra;
        String nombreObraFinal;

        anhoPrimeraObra = 10000;
        contador = 0;
        anho = in.nextInt();
        in.nextLine();
        obras = in.nextInt();
        nombreObraFinal = "";

        for (int i = 0; i < obras; i++) {

            anhoObra = in.nextInt();
            nombreObra = in.nextLine().substring(1);

            if (anhoObra >= anho) {

                contador++;

                if (anhoObra < anhoPrimeraObra) {
                    anhoPrimeraObra = anhoObra;
                    nombreObraFinal = nombreObra;
                }
            }
        }
        if (contador == obras) {
            System.out.println("TODAS");
        } else if (nombreObraFinal.isEmpty()) {
            System.out.println("NINGUNA");
        } else {
            System.out.println(nombreObraFinal);
        }

    }

    public static void main(String[] args) {

        while (in.hasNext()) {
            solve();
        }
    }
}
