public class Colaborador {
    private String nombre;
    private String email;

    //Para instanciar un objeto Colaborador solo hace falta su nombre y su mail
    public Colaborador(String nombre, String email) {
        this.email = email;
        this.nombre = nombre;
    }

    public String verEstadoTarjeta(Tarjeta t){
        return t.getEstado();
    }

    //Devuelve false si el colaborador no esta asignado a la tarjeta
    public boolean comentar(Tarjeta t, String texto){
        if(!t.estaAsignado(this)){
            return false;
        }
        t.agregarComentario(nombre + ": " + texto);
        return true;
    }

    //Devuelve false si el colaborador no esta asignado a la tarjeta
    public boolean completarTarjeta(Tarjeta t){
        if(!t.estaAsignado(this)){
            return false;
        }
        t.marcarCompletada();
        return true;
    }
}
