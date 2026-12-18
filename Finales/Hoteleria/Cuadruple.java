public class Cuadruple extends Habitacion {
    private static final int CAPACIDAD = 4;
    private static final double COSTO_POR_DIA = 3500;


    public Cuadruple(int numero) {
        super(String.format("C%02d", numero));
    }
    //Misma logica de Doble cumple para Cuadruple

    
    @Override
    public double getCostoPorDia() { return COSTO_POR_DIA; }
    
    @Override
    public int getCapacidad() { return CAPACIDAD; }
    



}