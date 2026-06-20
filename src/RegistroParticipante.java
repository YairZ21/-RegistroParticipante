import java.util.Scanner;
public class RegistroParticipante {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el nombre del participante: ");
        String nombre = scanner.nextLine();

        System.out.print("Ingrese la edad del participante: ");
        int edad = scanner.nextInt();

        System.out.println("\nTipos de entrada: ");
        System.out.println("1. Entrada General");
        System.out.println("2. Estudiante");
        System.out.println("3. Entrada VIP");
        System.out.println("4. Entrada Adulto Mayor");
        System.out.print("Seleccione el tipo de entrada (1-4): ");
        int tipoEntrada = scanner.nextInt();

        System.out.println("\n----Registro del Participante----");
        System.out.println("Nombre: " + nombre.toUpperCase());
        System.out.println("Edad: " + edad);
        System.out.println("Tipo de entrada: " + tipoEntrada);

        if (!nombre.isEmpty()) {
            System.out.println("¡Registro exitoso!");
        } else {
            System.out.println("Error: El nombre no puede estar vacío.");
        }

        String comprovandoAcceso;
        if (edad < 18) {
            comprovandoAcceso = "Acceso denegado. El participante es menor de edad.";
        } else if (edad > 60) {
            comprovandoAcceso = "Acceso permitido. El participante es adulto mayor.";
        } else {
            comprovandoAcceso = "Acceso permitido. El participante es mayor de edad.";
        }

        String tipoDeEntrada;
        String colorPulsera;
        switch (tipoEntrada) {
            case 1:
                tipoDeEntrada = "Entrada General";
                colorPulsera = "Azul";
                break;
            case 2:
                tipoDeEntrada = "Estudiante";
                colorPulsera = "Verde";
                break;
            case 3:
                tipoDeEntrada = "Entrada VIP";
                colorPulsera = "Dorado";
                break;
            case 4:
                tipoDeEntrada = "Entrada Adulto Mayor";
                colorPulsera = "Plata";
                break;
            default:
                tipoDeEntrada = "Tipo de entrada no válido";
                colorPulsera = "Sin asignar";
                break;
        }

        System.out.println("\n--- RESUMEN ---");
        System.out.println("Nombre: " + nombre.toUpperCase());
        System.out.println("Cantidad de caracteres: " + nombre.length());
        System.out.println("Primera letra: " + nombre.charAt(0));
        System.out.println("Edad: " + edad);
        System.out.println("Tipo de entrada: " + tipoDeEntrada);
        System.out.println("Color de pulsera: " + colorPulsera);
        System.out.println("Acceso: " + comprovandoAcceso);
        


        scanner.close();

    }
}