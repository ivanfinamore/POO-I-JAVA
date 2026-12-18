import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);   //Creo el atributo a nivel clase, compartido por ambos metodos

    public static void main(String args[]){
        

        Hotel hotel = new Hotel();

        int opcion;
        do { 
            System.out.println("1) Check-in\n2) Check-out\n3) Mostrar ocupacion\n0) Salir");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion){
                case 1: 
                    System.out.println("\nCapacidad requerida de la habitacion: (2,3,4)");
                    int cap = sc.nextInt();
                    sc.nextLine();

                    System.out.println("\nTitular");
                    Persona tit = pedirPersona();

                    System.out.println("\nIngresar ocupantes restantes de la habitacion");
                    ArrayList<Persona> ocupantes = new ArrayList<>();
                    for(int i = 0; i < cap - 1; i++){
                        Persona ocupante = pedirPersona();
                        ocupantes.add(ocupante);
                    }

                    hotel.checkIn(cap, tit, ocupantes);

                    break;
                
                case 2:
                    System.out.println("\nIngresar codigo de la habitacion: ");
                    String cod = sc.nextLine();

                    System.out.println("\nIngresar cantidad de dias que ocupo la habitacion: ");
                    int dias = sc.nextInt();

                    double monto = hotel.checkOut(cod, dias);
                    if(monto == -1){    //si la funcion devolvio codigo de error (ver motivos en checkOut en Hotel)
                        System.out.println("\nCodigo invalido o habitacion desocupada.");
                        break;
                    }

                    System.out.println("\nMonto a pagar: $" +monto);
                    break;

                case 3:
                    hotel.mostrarOcupacion();
                    break;
                
                case 0:
                    System.out.println("Saliendo...");
                    break;
                
                default:
                    System.out.println("Opcion invalida.");
                    
            }

        } while (opcion!=0);

    }

    private static Persona pedirPersona(){
        System.out.println("\nNombre: ");
        String nombre = sc.nextLine();

        System.out.println("Apellido: ");
        String apellido = sc.nextLine();

        System.out.println("Genero: (F/M)");
        String genero = sc.nextLine();

        System.out.println("DNI: ");
        String dni = sc.nextLine();

        System.out.println("Edad: ");
        int edad = sc.nextInt();
        sc.nextLine();

        Persona persona = new Persona(nombre, apellido, genero, dni, edad);

        return persona;
    }
}
