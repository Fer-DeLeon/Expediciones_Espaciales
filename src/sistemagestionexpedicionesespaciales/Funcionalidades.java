package sistemagestionexpedicionesespaciales;

import java.util.ArrayList;

import java.util.List;

public class Funcionalidades {
    List <Nave> naves = new ArrayList<>();

    public void agregarNave(Nave e) { 
        try {
            if (naves.contains(e)) {
                throw new ExcepcionNave("Ya existe la nave llamada " + e.getNombre() +
                        ", cuyo anio de lanzamiento es " + e.getAnioDeLanzamiento());            
            }
            naves.add(e);
            System.out.println("Nave creada. Los datos se agregaron a la central espacial");
        } catch (ExcepcionNave ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
    
    public void mostrarNaves() { 
        if (naves.isEmpty()) {
            System.out.println("No existen naves registradas");
        } else {
            System.out.println("Las naves que se encuentran registradas son: ");
            for (Nave nave : naves) {
                System.out.println(nave);
            }
        }
    }    
                
    public void iniciarExploracion() {
        if (naves.isEmpty()) {
            System.out.println("No existen naves registradas");
            return ;    
        }
        System.out.println("Las siguientes naves realizaran la exploracion: ");
        
        for (Nave nave : naves) {
            if (nave instanceof Exploracion exploracion) {
                exploracion.Explorar();
            }
        }
        for (Nave nave : naves) {
            if (!(nave instanceof Exploracion)) {
                System.out.println("La nave " + nave.getNombre() + " es un crucero estelar, por lo cual no puede realizar exploracion");
            }
        }
    }    
}    