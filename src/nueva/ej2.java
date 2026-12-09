package nueva;

import java.util.Scanner;

public class ej2 {
    
     private static boolean añoBisiesto(int año) {
        return (año % 400 == 0 || año % 4 == 0 && año % 100 != 0);
    }

    private static int dias(int mes, int año) {
        if (mes == 4 || mes == 6 || mes == 9 || mes == 11) 
            return 30;
         else if (mes == 2) 
            if (añoBisiesto(año)) 
                return 29;
             else 
                return 28;
            
         else 
            return 31;
        }
    
        
    public static void main(String[] args) {     
              
        Scanner in = new Scanner(System.in);
        int dia, mes, año;
               
        System.out.println("fecha: ");

        int diasMax;
        
        String fecha = in.nextLine();
        dia = Integer.parseInt(fecha.substring(0, 2));
        mes = Integer.parseInt(fecha.substring(3, 5));
        año = Integer.parseInt(fecha.substring(6));
        
        if(mes >= 1 && mes <= 12){
        
        diasMax = dias(mes, año);
        
        if (dia <= diasMax)
            System.out.println("Fecha correcta");
        else
            System.out.println("Fecha incorrecta");
        }
        else 
            System.out.println("Fecha incorrecta");
    }
            
}
