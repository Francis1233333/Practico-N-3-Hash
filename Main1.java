package Practico3;
import java.util.Scanner;
/*REFLEXIÓN - "ÍNDICE DE ESTUDIANTES"
1. ¿Dónde hubo más colisiones?
Las colisiones aparecen cuando dos legajos daban la misma posición en la tabla hash. 
Por ejemplo, algunos legajos terminaron en la misma posición (AAA1 Y AAAB Colisiona, y lo muestra en el case 6) y se tuvo que aplicar 
exploración cuadrática para encontrar otro lugar libre. No hubo demasiadas colisiones 
porque la tabla tenía bastante espacio.
2. ¿Qué tan eficiente fue la exploración cuadrática?
La exploración cuadrática funcionó bien porque permitió buscar otra posición libre 
rápidamente cuando había colisiones. Además, ayudó a distribuir mejor los estudiantes 
en la tabla en lugar de agruparlos todos juntos.
3. ¿Qué pasaría si el tamaño no fuera primo?
Si el tamaño de la tabla no fuera primo, podrían aparecer más problemas al buscar 
posiciones libres. Algunas posiciones podrían no utilizarse nunca y aumentarían las 
colisiones. */
public class Main1 {
    private static Universidad universidad;
    private static Scanner scanner;
 
    public static void main(String[] args) {
        universidad = new Universidad(15);
        scanner = new Scanner(System.in);
        
        int opcion;
        
        System.out.println("SISTEMA DE GESTIÓN DE ESTUDIANTES - UNIVERSIDAD");
        System.out.println("(Índice Hash con Exploración Cuadrática)");
 
        do {
            mostrarMenu();
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();
 
            switch (opcion) {
                case 1:
                    agregarEstudiante();
                    break;
                case 2:
                    buscarEstudiante();
                    break;
                case 3:
                    universidad.mostrarEstudiantes();
                    break;
                case 4:
                    universidad.getIndice().mostrarTabla();
                    break;
                case 5:
                    universidad.getIndice().mostrarEstadisticas();
                    break;
                case 6:
                    universidad.getIndice().mostrarTablaTrabajoCompleta();
                    break;
                case 7:
                    System.out.println("Hasta luego");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 7);
 
        scanner.close();
    }
 
    private static void mostrarMenu() {
        System.out.println("\nMENÚ PRINCIPAL");
        System.out.println("1. Agregar estudiante");
        System.out.println("2. Buscar estudiante por legajo");
        System.out.println("3. Mostrar todos los estudiantes (array)");
        System.out.println("4. Mostrar tabla hash");
        System.out.println("5. Mostrar estadísticas del índice");
        System.out.println("6. Mostrar tabla de trabajo");
        System.out.println("7. Salir");
    }
 
    private static void agregarEstudiante() {
        System.out.println("\nAGREGAR NUEVO ESTUDIANTE");
 
        System.out.print("Ingrese legajo (ej: AB12, EST001): ");
        String legajo = scanner.nextLine().toUpperCase();
 
        if (universidad.buscarEstudiante(legajo) != null) {
            System.out.println("ERROR: El legajo " + legajo + " ya existe.");
            return;
        }
 
        System.out.print("Ingrese nombre: ");
        String nombre = scanner.nextLine();
 
        System.out.print("Ingrese apellido: ");
        String apellido = scanner.nextLine();
 
        System.out.print("Ingrese edad: ");
        int edad = scanner.nextInt();
        scanner.nextLine();
 
        System.out.print("Ingrese carrera: ");
        String carrera = scanner.nextLine();
 
        System.out.print("Ingrese promedio (1-10): ");
        double promedio = scanner.nextDouble();
        scanner.nextLine();
        
        while (promedio < 1 || promedio > 10) {
            System.out.println("El promedio debe estar entre 1 y 10.");
            System.out.print("Ingrese promedio (1-10): ");
            promedio = scanner.nextDouble();
            scanner.nextLine();
        }
 
        Estudiante e = new Estudiante(nombre, apellido, edad, carrera, promedio, legajo);
        universidad.agregarEstudiante(e);
    }
 
    private static void buscarEstudiante() {
        System.out.println("\nBUSCAR ESTUDIANTE POR LEGAJO");
 
        System.out.print("Ingrese legajo a buscar: ");
        String legajo = scanner.nextLine().toUpperCase();
 
        Estudiante encontrado = universidad.buscarEstudiante(legajo);
 
        if (encontrado != null) {
            System.out.println("\nEstudiante encontrado");
            System.out.println("DATOS DEL ESTUDIANTE");
            System.out.printf("Legajo:    %s\n", encontrado.getLegajo());
            System.out.printf("Nombre:    %s %s\n", encontrado.getNombre(), encontrado.getApellido());
            System.out.printf("Edad:      %d\n", encontrado.getEdad());
            System.out.printf("Carrera:   %s\n", encontrado.getCarrera());
            System.out.printf("Promedio:  %.2f\n", encontrado.getPromedio());
        } else {
            System.out.println("\nEstudiante con legajo '" + legajo + "' no encontrado.");
        }
    }
}