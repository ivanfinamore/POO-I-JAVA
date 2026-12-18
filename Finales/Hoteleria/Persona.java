public class Persona {
    private final String nombre;
    private final String apellido;
    private final String genero;
    private final String dni;
    private final int edad;


    public Persona(String nombre, String apellido, String genero, String dni, int edad) {
        this.apellido = apellido;
        this.dni = dni;
        this.edad = edad;
        this.genero = genero;
        this.nombre = nombre;
    }


    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getGenero() { return genero; }
    public String getDni() { return dni; }
    public int getEdad() { return edad; }


    
    public boolean esJubilado(){
        if (getGenero().equalsIgnoreCase("f")){
            return getEdad() >= 65;
        } else if (getGenero().equalsIgnoreCase("m")) {
            return getEdad() >= 70;
        }
        return false;
    }


    
}