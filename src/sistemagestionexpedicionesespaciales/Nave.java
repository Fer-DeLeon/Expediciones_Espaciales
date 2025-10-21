
package sistemagestionexpedicionesespaciales;

import java.util.Objects;

public abstract class Nave {
    private String Nombre;
    private int CapacidadDeTripulacion;
    private int AnioDeLanzamiento;

    public Nave(String Nombre, int CapacidadDeTripulacion, int AnioDeLanzamiento) {
        this.Nombre = Nombre;
        this.CapacidadDeTripulacion = CapacidadDeTripulacion;
        this.AnioDeLanzamiento = AnioDeLanzamiento;    
    }

    public String getNombre() {
        return Nombre;
    }

    public int getCapacidadDeTripulacion() {
        return CapacidadDeTripulacion;
    }

    public int getAnioDeLanzamiento() {
        return AnioDeLanzamiento;
    }
    
    protected String atributosEnComun() {
        System.out.println("El nombre de la nave es " + Nombre + ", la capacidad de tripulacion es de " + CapacidadDeTripulacion 
                +", el anio de lanzamiento es " + AnioDeLanzamiento); 
        return "";
    }
    
    @Override
    public String toString() {
        return atributosEnComun();
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }

        final Nave other = (Nave) obj; 
        return Objects.equals(this.Nombre, other.Nombre) &&
                this.AnioDeLanzamiento == other.AnioDeLanzamiento;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(Nombre, AnioDeLanzamiento);
    }
    
}