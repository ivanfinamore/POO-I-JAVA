import java.util.ArrayList;

public class Lista implements Completable{
    private String nombre;
    private String estado;
    private ArrayList<Tarjeta> tarjetas;

    //Las tarjetas se van agregando, no son necesarias para instanciar una lista
    public Lista(String nombre) {
        this.nombre = nombre;
        this.tarjetas = new ArrayList<>();
        this.estado = PENDIENTE;
    }


    public void agregarTarjeta(Tarjeta t){
        if(!tarjetas.contains(t)){
            tarjetas.add(t);
        }
    }

    public void eliminarTarjeta(Tarjeta t){
        tarjetas.remove(t);
    }

    public void editar(String nombre){
        this.nombre = nombre;
    }

    public boolean tieneTarjeta(Tarjeta t){
        return tarjetas.contains(t);
    }

    @Override
    public void ponerEnProgreso(){
        estado = EN_PROGRESO;
    }

    @Override
    public void marcarCompletada(){
        for (Tarjeta t : tarjetas){
            if (!t.getEstado().equals(COMPLETADA)){
                return;
            }
        }
        estado = COMPLETADA;
    }

    @Override
    public String getEstado(){
        return estado;
    }

    
}
