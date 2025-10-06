package TAREA_POO;

public class Paciente {
    String nombre;
    int edad;
    String enfermedad;

    public Paciente(String nombre, int edad, String enfermedad) {
        this.nombre = nombre;
        this.edad = edad;
        this.enfermedad = enfermedad;
    }
    void Atencion() {
        System.out.println(nombre + " esta recibiendo atencion medico. ");
    }
    public void diagnostico(){
        System.out.println( nombre + " esta diagnosticado con una enfermedad.");
    }
    public void medicamento(String medicamento) {
        System.out.println(nombre + " esta tomando: " + medicamento);
    }
}

