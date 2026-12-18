public class Doble extends Habitacion {
    private static final int CAPACIDAD = 2;
    private static final double COSTO_POR_DIA = 2000;

    
    public Doble(int numero) {
        super(String.format("D%02d", numero));
    }
    //llama al constructor de Habitacion, que guarda "D01" en su atributo codigo

    
    @Override
    public double getCostoPorDia() { return COSTO_POR_DIA; }

    @Override
    public int getCapacidad() { return CAPACIDAD; }



}