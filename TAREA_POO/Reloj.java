package TAREA_POO;

public class Reloj {

    String marca;
    String tipo;
    int hora;

    public Reloj(String marca, String tipo, int hora) {
        this.marca = marca;
        this.tipo = tipo;
        this.hora = hora;
    }

    public void most_Hora() {
        System.out.println("La hora actual es: " + hora + ":00");
    }

    public void Cam_Hora(int nuevaHora) {
        hora = nuevaHora;
        System.out.println("Hora cambiada a: " + hora + ":00");
    }

    public void informacion() {
        System.out.println("Reloj " + marca + " es tipo " + tipo);
    }

}
