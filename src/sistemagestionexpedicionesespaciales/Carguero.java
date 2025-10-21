package sistemagestionexpedicionesespaciales;

public class Carguero extends Nave implements Exploracion {
    private double CapacidadDeCarga;
    public Carguero(String Nombre, int CapacidadDeTripulacion, int AnioDeLanzamiento, double CapacidadDeCarga) {
        super(Nombre, CapacidadDeTripulacion, AnioDeLanzamiento); 
        this.CapacidadDeCarga = CapacidadDeCarga; 
    }

    public double getCapacidadDeCarga() {
        return CapacidadDeCarga;
    }      
        
    @Override
    public void Explorar() {
        System.out.println(getNombre() + " esta iniciando la exploracion");
    }
    
    @Override
    public String atributosEnComun() {
        return "El nombre de la nave es " + getNombre() + ", la capacidad de tripulacion es de " + getCapacidadDeTripulacion() 
                + ", el anio de lanzamiento es " + getAnioDeLanzamiento() + " y la capacidad de carga es de " + CapacidadDeCarga + " toneladas"; 
    }
    
}
