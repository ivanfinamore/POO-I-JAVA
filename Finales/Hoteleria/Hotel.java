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
        Habitacion h = buscarLibre(capacidad);
        if(h == null){
            return null;
        }

        if(!h.ocupar(titular,ocupantes)){   // ocupar() valida que la cantidad de ocupantes coincida con la capacidad - 1; si no coincide, no ocupa y se informa el error
            return null;                    
        }
        
        return h.getCodigo();           //retorna el codigo de la habitacion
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
