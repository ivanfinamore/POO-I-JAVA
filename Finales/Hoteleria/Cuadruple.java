public class Cuadruple extends Habitacion {
    private final static int CAPACIDAD = 4;
    private final static double COSTO_POR_DIA = 3500;


    public Cuadruple(int numero) {
        super(String.format("C%02d", numero));
    }
    //Misma logica de Doble cumple para Cuadruple

    
    @Override
    public double getCostoPorDia() { return COSTO_POR_DIA; }
    
    @Override
    public int getCapacidad() { return CAPACIDAD; }
    



}