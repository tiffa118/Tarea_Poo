package TAREA_POO;

public class PacienteMain {
    public static void main(String[] args) {
        Paciente Paciente1 = new Paciente("carlos", 30 ,"dolor de cabeza");
        Paciente Paciente2 = new Paciente("claudia", 45,"fiebre");
        Paciente Paciente3 = new Paciente("Stefany", 35,"gripe");

        Paciente1.Atencion();
        System.out.println("el nombre del paciente es: " + Paciente1.nombre);
        System.out.println("==================================");

        Paciente2.diagnostico();
        System.out.println("la paciente " + Paciente2.nombre + " esta con: " + Paciente2.enfermedad);
        System.out.println("====================================");

        Paciente3.medicamento(" pastillas ");
        System.out.println(Paciente3.nombre + " tiene: " + Paciente3.edad );

    }
}

