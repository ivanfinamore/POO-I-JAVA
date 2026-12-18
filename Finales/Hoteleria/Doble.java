public class Doble extends Habitacion {
    private final static int CAPACIDAD = 2;
    private final static double COSTO_POR_DIA = 2000;

    
    public Doble(int numero) {
        super(String.format("D%02d", numero));
    }
    //llama al constructor de Habitacion, que guarda "D01" en su atributo codigo
    //Para crear un objeto "Doble", no hace falta mas que el codigo.

    
    @Override
    public double getCostoPorDia() { return COSTO_POR_DIA; }

    @Override
    public int getCapacidad() { return CAPACIDAD; }



}