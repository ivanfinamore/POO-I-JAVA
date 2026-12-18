import java.util.ArrayList;

public abstract class Habitacion {
    private final String codigo;
    private Persona titular;
    private ArrayList <Persona> ocupantes;

    
    public Habitacion(String codigo) {
        this.codigo = codigo;
        this.titular = null;
        this.ocupantes = new ArrayList<>();
    }


    public String getCodigo() { return codigo; }
    public abstract int getCapacidad();
    public abstract double getCostoPorDia();
    
    

    public boolean estaOcupada(){
        return titular!=null;
    }


    public boolean ocupar(Persona titular, ArrayList <Persona> ocupantes){
        if (estaOcupada() || ocupantes.size() != (getCapacidad() - 1)){
            return false;               
        }

        this.titular = titular;         //guarda en la habitacion al titular que recibio por parametro
        this.ocupantes = ocupantes;     //guarda en la habitacion a los ocupantes que recibio por parametro
        return true;
    }


    public double liberar(int dias){
        double monto = getCostoPorDia() * dias;

        if(titular.esJubilado()){
            monto = monto*0.75;
        }

        titular = null;                 //se libera el titular de la habitacion (es el check-out visto desde la habitacion)
        ocupantes = new ArrayList<>();  //se libera a los ocupantes de la habitacion

        return monto;

    }


    //Esta funcion hace que cada habitacion muestre, junto a su codigo, al titular,
    // en caso de estar ocupada, o simplemente el texto "desocupada" en caso de no estarlo.
    public String getEstado(){
        if(estaOcupada()){
            return codigo + " - " + titular.getApellido() + ", " + titular.getNombre();
        }
        return codigo + " - Desocupado"; 
    }
    


}