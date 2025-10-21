package sistemagestionexpedicionesespaciales;

public class NaveExploracion extends Nave implements Exploracion {
    private tipoMision TipoMision; 
    public NaveExploracion(String Nombre, int CapacidadDeTripulacion, int AnioDeLanzamiento, tipoMision tipoMision) {
        super(Nombre, CapacidadDeTripulacion, AnioDeLanzamiento);
        this.TipoMision = tipoMision;  
    }
   
    @Override
    public void Explorar() {
        System.out.println(getNombre() + " esta iniciando la exploracion");
    }
    
    @Override
    public String atributosEnComun() {
        return "El nombre de la nave es " + getNombre() + ", la capacidad de tripulacion es de " + getCapacidadDeTripulacion() 
                + ", el anio de lanzamiento es " + getAnioDeLanzamiento() + " y el tipo de Mision es " + TipoMision; 
    }
    
}

