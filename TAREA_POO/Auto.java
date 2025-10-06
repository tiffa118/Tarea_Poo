package TAREA_POO;

public class Auto {
    //ATRIBUTOS
    String marca;
    String modelo;
    int velocidad;

    public Auto(String marca, String modelo, int velocidad) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidad = velocidad;
    }

    void acelerar() {
        System.out.println("el auto ahora va a " + velocidad + "km/h");

    }
    public void frenar() {
        velocidad = 0;
        System.out.println("el auto se ha detenido.");

    }
    public  void informacion(String actual) {
        System.out.println("auto: " + marca + " " + modelo + ", velocidad actual: " + velocidad + " km/h ");
    }
}



