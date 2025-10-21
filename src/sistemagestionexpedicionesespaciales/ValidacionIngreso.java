package sistemagestionexpedicionesespaciales;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ValidacionIngreso{
    
    public static int NumeroEntero(Scanner sc, String mensaje) {
        while(true) {
            System.out.println(mensaje);
            try {
                return sc.nextInt();
                } catch (InputMismatchException e) {
                    System.out.println("Error: ingrese un numero entero");
                    sc.next();
                }
            }            
        }
    
        public static double NumeroDecimal(Scanner sc, String mensaje) {
            while (true) {
                System.out.print(mensaje);
                try {
                    return sc.nextDouble();
                } catch(InputMismatchException e) {
                    System.out.println("Error: Ingrese un numero decimal valido.");
                    sc.next();
                }
            }
        }
}

