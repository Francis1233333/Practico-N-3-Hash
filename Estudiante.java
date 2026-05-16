package Practico3;
public class Estudiante {
    private String nombre;
    private String apellido;
    private int edad;
    private String carrera;
    private double promedio;
    private String legajo; // Para el índice hash
 
    // Constructor sin parámetros
    public Estudiante() {
        this.nombre = "";
        this.apellido = "";
        this.edad = 0;
        this.carrera = "";
        this.promedio = 0.0;
        this.legajo = "";
    }
 
    // Constructor con parámetros
    public Estudiante(String nombre, String apellido, int edad, String carrera, double promedio, String legajo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.carrera = carrera;
        this.promedio = promedio;
        this.legajo = legajo;
    }
 
    // Getters
    public String getNombre() {
        return nombre;
    }
 
    public String getApellido() {
        return apellido;
    }
 
    public int getEdad() {
        return edad;
    }
 
    public String getCarrera() {
        return carrera;
    }
 
    public double getPromedio() {
        return promedio;
    }
 
    public String getLegajo() {
        return legajo;
    }
 
    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
 
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
 
    public void setEdad(int edad) {
        this.edad = edad;
    }
 
    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }
 
    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }
 
    public void setLegajo(String legajo) {
        this.legajo = legajo;
    }
 
    // toString para imprimir
    @Override
    public String toString() {
        return "Estudiante{" +
                "legajo='" + legajo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", edad=" + edad +
                ", carrera='" + carrera + '\'' +
                ", promedio=" + promedio +
                '}';
    }
}