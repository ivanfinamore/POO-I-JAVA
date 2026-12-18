import java.util.ArrayList;

public class Hotel {
    private final ArrayList <Habitacion> habitaciones = new ArrayList<>();  //Es final para que la lista se cree una vez y nunca se reemplace

    public Hotel() {
        crearHabitaciones();
    }



    private void crearHabitaciones(){
        for (int i = 1; i <= 12; i++) {
            habitaciones.add(new Doble(i));
        }
        for (int i = 1; i <= 8; i++) {
            habitaciones.add(new Triple(i));
        }
        for (int i = 1; i <= 5; i++) {
            habitaciones.add(new Cuadruple(i));
        }
    }

    //Buscar habitacion libre segun capacidad (metodo interno)
    private Habitacion buscarLibre(int capacidad){
        for (Habitacion h : habitaciones){
            if (h.getCapacidad() == capacidad && !h.estaOcupada()){
                return h;
            }
        }
        return null;
    }

    //Buscar habitacion por codigo (metodo interno)
    private Habitacion buscarPorCodigo(String codigo){
        for (Habitacion h : habitaciones){
            if (h.getCodigo().equalsIgnoreCase(codigo)){
                return h;
            }
        }
        return null;
    }

    
    public String checkIn(int capacidad, Persona titular, ArrayList<Persona> ocupantes){
        if (ocupantes.size() != capacidad - 1){     //la lista de ocupantes no coincide con la capacidad pedida (capacidad - 1, sin contar al titular)
            return null;
        }

        Habitacion h = buscarLibre(capacidad);
        if(h == null){                              //no hay habitaciones libres de esa capacidad
            return null;
        }

        h.ocupar(titular,ocupantes);                //ocupa la habitacion con el titular y los ocupantes
        return h.getCodigo();                       //retorna el codigo de la habitacion asignada
    }


    public double checkOut(String codigo, int dias){
        Habitacion h = buscarPorCodigo(codigo);

        if (h == null || !h.estaOcupada() || dias <= 0){ //si el codigo no existe, la habitacion esta desocupada, o la cantidad de dias es 0 devuelve codigo de error
            return -1;
        }
        
        return h.liberar(dias);

    }

    //Esta funcion es la que pide el enunciado para que el hotel muestre el estado de disponibilidad de cada habitacion
    public void mostrarOcupacion(){
        for (Habitacion h : habitaciones){
            System.out.println(h.getEstado());
        }
    }

}
