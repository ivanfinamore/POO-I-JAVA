import java.time.LocalDate;

public class Administrador extends Colaborador {

    public Administrador(String nombre, String email) {
        super(nombre, email);
    }
    

    public Proyecto crearProyecto(String nombre, String descripcion, LocalDate fechaInicio){
        return new Proyecto(nombre, descripcion, fechaInicio, this); //this = este administrador
    }

    public Lista agregarLista(Proyecto p, String nombre){
        if(!p.esAdministrador(this)){   //Se verifica que sea administrador del proyecto
            return null;
        }

        Lista l = new Lista(nombre);   
        p.agregarLista(l);
        return l;
    }

    public void eliminarLista(Proyecto p, Lista l){
        if(p.esAdministrador(this)){
            p.eliminarLista(l);
        }
    }

    public void editarLista(Lista l, String nombre){
        l.editar(nombre);
    }

    public Tarjeta agregarTarjeta(Proyecto p, Lista l, String titulo, String descripcion){
        if(!p.esAdministrador(this) || !p.tieneLista(l)){   //Antes de agregar una tarjeta a una lista, pregunta si es administrador de tal proyecto, y si la lista pertenece al proyecto
            return null;
        }
        Tarjeta t = new Tarjeta(titulo, descripcion);
        l.agregarTarjeta(t);

        return t;
    }

    public void eliminarTarjeta(Lista l, Tarjeta t){
        l.eliminarTarjeta(t);
    }

    public void editarTarjeta(Tarjeta t, String titulo, String descripcion){
        t.editar(titulo, descripcion);
    }

    //Asignar tarjeta a un colaborador. Devuelve false si no es admin del proyecto, si la tarjeta no es del proyecto o si el colaborador no es miembro
    public boolean asignarTarjeta(Proyecto p, Tarjeta t, Colaborador c){
        if(!p.esAdministrador(this) || !p.tieneTarjeta(t) || !p.esMiembro(c)){
            return false;
        }
        t.asignarColaborador(c);
        return true;
    }

    //Asignar un colaborador a un proyecto. Devuelve false si no es admin del proyecto
    public boolean asignarMiembro(Proyecto p, Colaborador c){
        if(!p.esAdministrador(this)){
            return false;
        }
        p.agregarMiembro(c);
        return true;
    }

    public void eliminarMiembro(Proyecto p, Colaborador c){ //Eliminar un colaborador de un proyecto
        if(p.esAdministrador(this)){
            p.eliminarMiembro(c);
        }
    }




}
