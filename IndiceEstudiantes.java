package Practico3;
import java.util.ArrayList;
 
public class IndiceEstudiantes {
    private Estudiante[] tabla;
    private int tamaño;
    private double factorCargaMax;
    private int cantidadActual;
    
    private int totalColisiones;
    private int[] colisionesPorPosicion;
    private ArrayList<String> registroInserciones;
 
    // Constructor
    public IndiceEstudiantes(int tamaño, double factorCargaMax) {
        this.tamaño = tamaño;
        this.factorCargaMax = factorCargaMax;
        this.tabla = new Estudiante[tamaño];
        this.cantidadActual = 0;
        this.totalColisiones = 0;
        this.colisionesPorPosicion = new int[tamaño];
        this.registroInserciones = new ArrayList<>();
        
        for (int i = 0; i < tamaño; i++) {
            this.tabla[i] = null;
        }
    }
 
    // Función hash: suma de ASCII mod 17
    private int hash(String clave) {
        int suma = 0;
        for (char c : clave.toCharArray()) {
            suma += (int) c;
        }
        return suma % tamaño;
    }
 
    private int calcularAsciiTotal(String legajo) {
        int suma = 0;
        for (char c : legajo.toCharArray()) {
            suma += (int) c;
        }
        return suma;
    }
 
    private void registrarInsercion(String legajo, int asciiTotal, int hashBase, boolean huboColision, int intentos, int posicionFinal) {
    String registro = String.format("%-8s | %11d | %4d | %8s | %8d | %14d", 
                                    legajo, asciiTotal, hashBase, 
                                    (huboColision ? "Si" : "No"), intentos, posicionFinal);
    registroInserciones.add(registro);
}
    public boolean insertar(Estudiante e) {
 
        double factorCargaActual = (double) cantidadActual / tamaño;
        if (factorCargaActual >= factorCargaMax) {
            System.out.println("ERROR: Factor de carga máximo alcanzado (" + factorCargaMax + ")");
            System.out.println("   No se puede insertar: " + e.getLegajo());
            return false;
        }
 
        int posBase = hash(e.getLegajo());
        int asciiTotal = calcularAsciiTotal(e.getLegajo());
        int i = 0;
        int posActual = posBase;
        boolean huboColision = false;
        while (i < tamaño) {
            posActual = (posBase + i * i) % tamaño;
 
            if (tabla[posActual] == null) {
                tabla[posActual] = e;
                cantidadActual++;
                
                if (i > 0) {
                    totalColisiones++;
                    colisionesPorPosicion[posBase]++;
                    huboColision = true;
                }
                
                registrarInsercion(e.getLegajo(), asciiTotal, posBase, huboColision, i, posActual);
                return true;
            }
 
            if (tabla[posActual].getLegajo().equals(e.getLegajo())) {
                System.out.println("El legajo " + e.getLegajo() + " ya existe");
                return false;
            }
 
            i++;
        }
        System.out.println("ERROR: No se pudo insertar " + e.getLegajo() + " (tabla llena)");
        return false;
    }
    public Estudiante buscar(String legajo) {
        int posBase = hash(legajo);
        int i = 0;
        int posActual = posBase;
 
        while (i < tamaño) {
            posActual = (posBase + i * i) % tamaño;
 
            if (tabla[posActual] == null) {
                return null;
            }
            if (tabla[posActual].getLegajo().equals(legajo)) {
                return tabla[posActual];
            }
            i++;
        }
        return null;
    }
    public void mostrarTabla() {
        System.out.println("TABLA HASH - ÍNDICE DE ESTUDIANTES ");
        for (int i = 0; i < tamaño; i++) {
            if (tabla[i] != null) {
                System.out.printf("║ [%2d] %-60s ║\n", i, 
                    tabla[i].getLegajo() + " - " + tabla[i].getNombre());
            } else {
                System.out.printf("║ [%2d] %-60s ║\n", i, "[VACÍO]");
            }
        }
    }
 
    public void mostrarTablaTrabajoCompleta() {
    System.out.println("\nTABLA DE TRABAJO");
    System.out.println("Legajo   | ASCII total | h(k) | Colision | Intentos | Posicion final");
    System.out.println("---------|-------------|------|----------|----------|---------------");
    for (String registro : registroInserciones) {
        System.out.println(registro);
    }
}
    public void mostrarEstadisticas() {
        double factorCargaActual = (double) cantidadActual / tamaño;
        
        System.out.println("\n╔═══════════════════════════════════════════════════╗");
        System.out.println("║          ESTADÍSTICAS DEL ÍNDICE HASH             ║");
        System.out.println("╠═══════════════════════════════════════════════════╣");
        System.out.printf("║ Tamaño de tabla:        %2d                        ║\n", tamaño);
        System.out.printf("║ Elementos actuales:     %2d                        ║\n", cantidadActual);
        System.out.printf("║ Factor carga máximo:    %.1f (%.0f%%)                 ║\n", 
            factorCargaMax, factorCargaMax * 100);
        System.out.printf("║ Factor carga actual:    %.1f (%.0f%%)                  ║\n", 
            factorCargaActual, factorCargaActual * 100);
        System.out.printf("║ Total colisiones:       %2d                      6  ║\n", totalColisiones);
        System.out.println("╠═══════════════════════════════════════════════════╣");
        System.out.println("║ Colisiones por posición base:                     ║");
        for (int i = 0; i < tamaño; i++) {
            if (colisionesPorPosicion[i] > 0) {
                System.out.printf("║   Posición %2d:          %2d colisiones ║\n", 
                    i, colisionesPorPosicion[i]);
            }
        }
        System.out.println("╚═══════════════════════════════════════════════════╝");
    }
 
    // Getters para análisis
    public int getTamaño() {
        return tamaño;
    }
 
    public int getCantidadActual() {
        return cantidadActual;
    }
 
    public int getTotalColisiones() {
        return totalColisiones;
    }
 
    public Estudiante[] getTabla() {
        return tabla;
    }
}