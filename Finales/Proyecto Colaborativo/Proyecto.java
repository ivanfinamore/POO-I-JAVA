import java.time.LocalDate;
import java.util.ArrayList;

public class Proyecto {
    private String nombre;
    private String descripcion;
    private LocalDate fechaInicio;
    private final Administrador administrador;
    private final ArrayList<Lista> listas;
    private final ArrayList<Colaborador> colaboradores;

    public Proyecto(String nombre, String descripcion, LocalDate fechaInicio, Administrador administrador) {
        this.administrador = administrador;
        this.descripcion = descripcion;
        this.fechaInicio = fechaInicio;
        this.nombre = nombre;
        this.listas = new ArrayList<>();
        this.colaboradores = new ArrayList<>();
        colaboradores.add(administrador);       //El administrador crea el proyecto, entonces tambien es miembro del mismo
    }

    public boolean esAdministrador(Colaborador c){
        return administrador == c;
    }

    public void agregarLista(Lista l){
        if(!listas.contains(l)){
            listas.add(l);
        }
    }

    public void eliminarLista(Lista l){
        listas.remove(l);
    }

    public boolean tieneLista(Lista l){
        return listas.contains(l);
    }

    public void agregarMiembro(Colaborador c){
        if(!colaboradores.contains(c)){
            colaboradores.add(c);
        }
    }

    public void eliminarMiembro(Colaborador c){
        if(c != administrador){
            colaboradores.remove(c);
        }
    }

    public boolean tieneTarjeta(Tarjeta t){
        for(Lista l : listas){
            if(l.tieneTarjeta(t)){
                return true;
            }
        }
        return false;
    }

    public boolean esMiembro(Colaborador c){
        return colaboradores.contains(c);
    }




}
