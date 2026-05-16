package Practico3;

public class Universidad {
    private Estudiante[] estudiantes;
    private IndiceEstudiantes indice;
    private int cantidadEstudiantes;
    private int capacidadMaxima;
 
    public Universidad(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
        this.estudiantes = new Estudiante[capacidadMaxima];
        this.indice = new IndiceEstudiantes(17, 0.7);
        this.cantidadEstudiantes = 0;
    }
    public boolean agregarEstudiante(Estudiante e) {

        if (cantidadEstudiantes >= capacidadMaxima) {
            System.out.println("ERROR: Universidad llena. No se puede agregar más estudiantes.");
            return false;
        }
 
        if (e.getLegajo() == null || e.getLegajo().isEmpty()) {
            System.out.println("ERROR: El legajo no puede estar vacío.");
            return false;
        }
        if (buscarEstudiante(e.getLegajo()) != null) {
            System.out.println("ERROR: El legajo " + e.getLegajo() + " ya existe.");
            return false;
        }
        estudiantes[cantidadEstudiantes] = e;
        cantidadEstudiantes++;
 
        if (indice.insertar(e)) {
            System.out.println("✓ Estudiante agregado correctamente: " + e.getLegajo());
            return true;
        } else { 
            cantidadEstudiantes--;
            estudiantes[cantidadEstudiantes] = null;
            System.out.println("No se pudo agregar al índice.");
            return false;
        }
    }
    public Estudiante buscarEstudiante(String legajo) {
        return indice.buscar(legajo);
    }
 
    public void mostrarEstudiantes() {
        if (cantidadEstudiantes == 0) {
            System.out.println("\nNo hay estudiantes registrados.");
            return;
        }
 
        System.out.println("LISTADO DE ESTUDIANTES (ARRAY)");
        System.out.printf("║ %-10s ║ %-20s ║ %-20s ║ %-8s ║ %-8s ║\n",
                "LEGAJO", "NOMBRE", "CARRERA", "EDAD", "PROMEDIO");
 
        for (int i = 0; i < cantidadEstudiantes; i++) {
            Estudiante e = estudiantes[i];
            System.out.printf("║ %-10s ║ %-20s ║ %-20s ║ %-8d ║ %-8.2f ║\n",
                    e.getLegajo(),
                    e.getNombre() + " " + e.getApellido(),
                    e.getCarrera(),
                    e.getEdad(),
                    e.getPromedio());
        }
    }
    public int getCantidadEstudiantes() {
        return cantidadEstudiantes;
    }
 
    public IndiceEstudiantes getIndice() {
        return indice;
    }
 
    public Estudiante[] getEstudiantes() {
        return estudiantes;
    }
}
 