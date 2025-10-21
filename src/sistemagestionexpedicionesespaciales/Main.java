package sistemagestionexpedicionesespaciales;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Funcionalidades funcionalidades = new Funcionalidades();
        DatosNave datosNave = new DatosNave (funcionalidades);
        
        Scanner sc = new Scanner(System.in);
        int opcion = -1;
        
        do {
            System.out.println(" ---- MENU PRINCIPAL ----");
            System.out.println("1. Agregar una nave nueva");
            System.out.println("2. Mostrar informacion de las naves");
            System.out.println("3. Inciar la exploracion");
            System.out.println("4. Salir");
            System.out.println("Elige una opcion: ");
            
            if (sc.hasNextInt()) {
                opcion = sc.nextInt();
            } else {
                sc.next();
                opcion = -1;
            }
            
            switch(opcion) {
                case 1 -> {
                     datosNave.GenerarDatosNave();
                }
                case 2 -> {
                    funcionalidades.mostrarNaves();
                }
                case 3 -> {
                    funcionalidades.iniciarExploracion();
                }
                case 4 -> System.out.println("Saliendo...");
                default -> System.out.println("Opcion no valida, ingrese 1, 2, 3 o 4");

            }
        } while (opcion!= 4);
        sc.close();
            System.out.println("Fin de la demo");
    }   
}
