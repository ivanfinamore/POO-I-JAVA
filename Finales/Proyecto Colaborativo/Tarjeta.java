import java.util.ArrayList;

public class Tarjeta implements Completable{
    private String titulo;
    private String descripcion;
    private String estado;
    private final ArrayList<String> comentarios;
    private final ArrayList<Colaborador> colaboradores;


    //Al instanciar un  objeto tarjeta, se requiere solo el titulo y la descripcion
    public Tarjeta(String titulo, String descripcion) {
        this.descripcion = descripcion;
        this.titulo = titulo;
        this.estado = PENDIENTE;
        this.colaboradores = new ArrayList<>();
        this.comentarios = new ArrayList<>();

    }


    public void asignarColaborador(Colaborador c){
        if(!colaboradores.contains(c)){
            colaboradores.add(c);
        }
    }

    public boolean estaAsignado(Colaborador c){
        if(colaboradores.contains(c)){
            return true;
        }
        return false;
    }

    public void agregarComentario(String comentario){
        comentarios.add(comentario);
    }

    public void editar(String titulo, String descripcion){
        this.titulo = titulo;
        this.descripcion = descripcion;
    }


    @Override
    public void ponerEnProgreso(){
        estado = EN_PROGRESO;
    }

    @Override
    public void marcarCompletada(){
        estado = COMPLETADA;
    }

    @Override
    public String getEstado(){
        return estado;
    }


}
