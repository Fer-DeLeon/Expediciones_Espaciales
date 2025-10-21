package sistemagestionexpedicionesespaciales;
import java.util.Scanner;

public class DatosNave {
    private final Funcionalidades funcionalidades;
    
    public DatosNave(Funcionalidades funcionalidades) {
        this.funcionalidades = funcionalidades;
    }
    
    public void GenerarDatosNave() {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        int anio = 0;
        String nombre = "";
        Nave nuevaNave = null;
        int tripulacion = 0;

        while (true) {
            try {
                System.out.println("Elije el tipo de nave: 1. Cargueros 2. Cruceros Estelares 3. Naves de Exploracion");
                opcion = ValidacionIngreso.NumeroEntero(sc, "Ingrese opcion 1, 2 o 3: ");
                if (opcion < 1 || opcion > 3) {
                    throw new IllegalArgumentException("Opcion no valida");
                }
                sc.nextLine();
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
           
        while (true) {
            try {
                System.out.println("Ingrese el nombre de la nave: ");
                nombre = sc.nextLine();
            
                if (nombre.isEmpty()) {
                    throw new IllegalArgumentException("El nombre no puede estar vacio");
                }
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }   
        }
        
        while (true) {
            try {
                tripulacion = ValidacionIngreso.NumeroEntero(sc, "Ingrese la capacidad de tripulacion: ");
                if (tripulacion < 1) {
                    throw new ExcepcionNave("La tripulacion debe tener tripulantes.");
                }
                break;
            } catch (ExcepcionNave e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        
        while (true) {
            try {
                anio = ValidacionIngreso.NumeroEntero(sc, "Ingrese el anio de lanzamiento: ");
                if (anio < 1) {
                    throw new ExcepcionNave("El anio debe estar expresado en numeros positivos");
                }
                break;
            } catch (ExcepcionNave e) {
                System.out.println("Error: " + e.getMessage());
            }
        }        
        
        switch (opcion) {
            case 1 -> {
                while (true) {
                    try {
                        double carga = ValidacionIngreso.NumeroDecimal(sc, "Ingrese la capacidad de carga: ");
                        if (carga < 100 || carga > 500) {
                            throw new ExcepcionNave("La capacidad de carga debe ser entre 100 y 500 toneladas");
                        }                   
                        nuevaNave = new Carguero(nombre, tripulacion, anio, carga);
                        break;
                    } catch (ExcepcionNave e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
            }
            
            case 2 -> {
                while (true) {
                    try {
                        int pasajeros = ValidacionIngreso.NumeroEntero(sc, "Ingrese la cantidad de pasajeros: ");
                        if (pasajeros < 1) {
                            throw new ExcepcionNave("La nave debe tener una cantidad de pasajeros positiva");
                        }                 
                        nuevaNave = new CruceroEstelar(nombre, tripulacion, anio, pasajeros);
                        break;
                    } catch (ExcepcionNave e) {
                        System.out.println("Error: " + e.getMessage());
                    } 
                }
            }
            case 3 -> {
                while (true) {
                    try {
                        int tipo = ValidacionIngreso.NumeroEntero(sc, "Elije el tipo de mision: 1. Cartofragia, 2. Investigacion, 3. Contacto: ");
                        tipoMision mision = switch (tipo) {
                            case 1 -> tipoMision.CARTOGRAFIA;
                            case 2 -> tipoMision.INVESTIGACION;
                            case 3 -> tipoMision.CONTACTO;
                            default -> throw new ExcepcionNave("Error. Las misiones pueden ser 1, 2 o 3");
                        };
                        if (tipo < 1 || tipo > 3) {
                            throw new ExcepcionNave("El tipo de Mision debe ser 1, 2 o 3");
                        }
                        nuevaNave = new NaveExploracion(nombre, tripulacion, anio, mision);
                        break;
                    } catch (ExcepcionNave e) {
                        System.out.println("Error de creacion de Nave: " + e.getMessage());
                    } 
                }
            }
        }
        if (nuevaNave != null) {
            funcionalidades.agregarNave(nuevaNave);
        }
    }
}