package sistemagestionexpedicionesespaciales;

public class CruceroEstelar extends Nave {
    private int CapacidadDePasajeros;
    
    public CruceroEstelar (String Nombre, int CapacidadDeTripulacion, int AnioDeLanzamiento, int CapacidadDePasajeros) {
        super(Nombre, CapacidadDeTripulacion, AnioDeLanzamiento); 
        this.CapacidadDePasajeros = CapacidadDePasajeros;
    }

        public int getCapacidadDePasajeros() {
            return CapacidadDePasajeros;
        }
        
    @Override
    public String atributosEnComun() {
        return "El nombre de la nave es " + getNombre() + ", la capacidad de tripulacion es de " + getCapacidadDeTripulacion() 
                + ", el anio de lanzamiento es " + getAnioDeLanzamiento() + " y la cantidad de pasajeros es de " + CapacidadDePasajeros + " personas"; 
    }
}