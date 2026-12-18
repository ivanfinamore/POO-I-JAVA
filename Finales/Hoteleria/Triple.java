public class Triple extends Habitacion {
    private final static int CAPACIDAD = 3;
    private final static double COSTO_POR_DIA = 2800;


    public Triple(int numero) {
        super(String.format("T%02d", numero));
    } 
    //Misma logica de Doble cumple para Triple


    @Override
    public double getCostoPorDia() { return COSTO_POR_DIA; }
    
    @Override
    public int getCapacidad() { return CAPACIDAD; }
    
    
}
