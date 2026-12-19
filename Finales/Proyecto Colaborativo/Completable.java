public interface Completable {
    String PENDIENTE = "Pendiente";
    String EN_PROGRESO = "En progreso";
    String COMPLETADA = "Completada";

    //Las interfaces no tienen constructor porque no se pueden instanciar

    //Metodos abstractos. Toda clase que implemente la interfaz esta obligada a implementarlos con @Override
    public void ponerEnProgreso();
    public void marcarCompletada();
    String getEstado();
}
