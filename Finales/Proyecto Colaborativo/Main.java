// Compilar: javac *.java
// Ejecutar: java Main

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        Administrador ivan = new Administrador("Ivan", "ivan@gmail.com");
        Administrador juan = new Administrador("Juan", "juan@gmail.com");

        Colaborador colab1 = new Colaborador("Ignacio", "ignacio@gmail.com");
        Colaborador colab2 = new Colaborador("Joaquin", "joaquin@gmail.com");

        //Solo un administrador puede crear un proyecto
        Proyecto powerLab = ivan.crearProyecto("PowerLab", "e-commerce de suplementos deportivos", LocalDate.now());
        Proyecto marshallFragrance = juan.crearProyecto("Marshall Fragrance", "tienda online de perfumes", LocalDate.now());



        System.out.println("--- Asignacion de miembros ---");
        mostrar(ivan.asignarMiembro(powerLab, colab1), "Miembro agregado con exito", "Error. No es administrador del proyecto");
        mostrar(ivan.asignarMiembro(marshallFragrance, colab2), "Miembro agregado con exito", "Error. No es administrador del proyecto");   //Error: ivan no administra Marshall Fragrance
        mostrar(juan.asignarMiembro(marshallFragrance, colab2), "Miembro agregado con exito", "Error. No es administrador del proyecto");
        mostrar(juan.asignarMiembro(powerLab, colab2), "Miembro agregado con exito", "Error. No es administrador del proyecto");             //Error: juan no administra PowerLab



        System.out.println("\n--- Creacion de listas ---");
        Lista l1 = ivan.agregarLista(powerLab, "Catalogo de productos");
        mostrar(l1 != null, "Lista agregada con exito", "Error. No es administrador del proyecto");

        Lista l2 = juan.agregarLista(powerLab, "Pantalla de registrarse");                       //Error: juan no administra PowerLab
        mostrar(l2 != null, "Lista agregada con exito", "Error. No es administrador del proyecto");

        Lista l3 = juan.agregarLista(marshallFragrance, "Seccion de envios a domicilio");
        mostrar(l3 != null, "Lista agregada con exito", "Error. No es administrador del proyecto");



        System.out.println("\n--- Creacion de tarjetas ---");
        Tarjeta t1 = ivan.agregarTarjeta(powerLab, l1, "WheyProtein", "Proteina en polvo para ganar masa muscular");
        mostrar(t1 != null, "Tarjeta agregada con exito", "Error. No es administrador del proyecto o la lista no pertenece al proyecto");

        Tarjeta t2 = ivan.agregarTarjeta(powerLab, l1, "Energia", "Producto energizante para consumir previo a actividades fisicas demandantes");
        mostrar(t2 != null, "Tarjeta agregada con exito", "Error. No es administrador del proyecto o la lista no pertenece al proyecto");

        Tarjeta t3 = juan.agregarTarjeta(powerLab, l2, "Ingreso del nombre", "Input para registrar el nombre del futuro usuario");   //Error: juan no administra PowerLab
        mostrar(t3 != null, "Tarjeta agregada con exito", "Error. No es administrador del proyecto o la lista no pertenece al proyecto");

        Tarjeta t4 = juan.agregarTarjeta(marshallFragrance, l3, "Tom Ford Ombre Leather", "Perfume de uso exclusivamente nocturno en invierno. Con cuero como nota principal");
        mostrar(t4 != null, "Tarjeta agregada con exito", "Error. No es administrador del proyecto o la lista no pertenece al proyecto");

        Tarjeta t5 = juan.agregarTarjeta(marshallFragrance, l3, "YSL Y EDT", "Perfume de uso diario, fresco y llamativo. Con bergamota como nota principal");
        mostrar(t5 != null, "Tarjeta agregada con exito", "Error. No es administrador del proyecto o la lista no pertenece al proyecto");



        System.out.println("\n--- Asignacion de tarjetas ---");
        String errorAsignar = "Error. No es administrador del proyecto, la tarjeta no pertenece al proyecto o el colaborador no es miembro";
        mostrar(ivan.asignarTarjeta(powerLab, t3, colab2), "Colaborador asignado con exito", errorAsignar);           //Error: t3 nunca se creo (es null) y colab2 no es miembro de PowerLab
        mostrar(ivan.asignarTarjeta(powerLab, t1, colab1), "Colaborador asignado con exito", errorAsignar);           //Exito
        mostrar(ivan.asignarTarjeta(powerLab, t2, colab1), "Colaborador asignado con exito", errorAsignar);           //Exito
        mostrar(juan.asignarTarjeta(powerLab, t5, colab2), "Colaborador asignado con exito", errorAsignar);           //Error: juan no administra PowerLab y t5 es de otro proyecto
        mostrar(juan.asignarTarjeta(marshallFragrance, t5, colab2), "Colaborador asignado con exito", errorAsignar);  //Exito



        System.out.println("\n--- Comentarios ---");
        //La pertenencia al proyecto ya se verifico al asignar la tarjeta. Aca solo se controla que el colaborador este asignado a la tarjeta
        String errorComentar = "Error. El colaborador no esta asignado a la tarjeta";
        mostrar(colab1.comentar(t5, "Perfume muy recomendable"), "Comentario agregado con exito", errorComentar);     //Error: colab1 no esta asignado a t5
        mostrar(colab2.comentar(t5, "Perfume muy recomendable"), "Comentario agregado con exito", errorComentar);     //Exito
        mostrar(colab1.comentar(t1, "Suplemento de alta calidad"), "Comentario agregado con exito", errorComentar);   //Exito



        System.out.println("\n--- Estados de tarjetas ---");
        String errorCompletar = "Error. El colaborador no esta asignado a la tarjeta";
        System.out.println("Estado de t1: " + colab1.verEstadoTarjeta(t1));
        t1.ponerEnProgreso();
        System.out.println("Estado de t1: " + colab1.verEstadoTarjeta(t1));
        mostrar(colab1.completarTarjeta(t1), "Tarjeta t1 completada", errorCompletar);
        System.out.println("Estado de t1: " + colab1.verEstadoTarjeta(t1));

        mostrar(colab1.completarTarjeta(t5), "Tarjeta t5 completada", errorCompletar);       //Error: colab1 no esta asignado a t5
        mostrar(colab2.completarTarjeta(t5), "Tarjeta t5 completada", errorCompletar);       //Exito
        System.out.println("Estado de t5: " + colab2.verEstadoTarjeta(t5));



        System.out.println("\n--- Estado de la lista (interfaz Completable) ---");
        //Una lista solo se completa si todas sus tarjetas estan completadas
        l1.marcarCompletada();
        System.out.println("Estado de l1 (t2 todavia pendiente): " + l1.getEstado());

        mostrar(colab1.completarTarjeta(t2), "Tarjeta t2 completada", errorCompletar);
        l1.marcarCompletada();
        System.out.println("Estado de l1 (todas sus tarjetas completadas): " + l1.getEstado());
    }


    //Muestra el mensaje de exito o de error segun lo que devolvio la operacion
    public static void mostrar(boolean ok, String mensajeExito, String mensajeError){
        if (ok) {
            System.out.println(mensajeExito);
        } else {
            System.out.println(mensajeError);
        }
    }
}
