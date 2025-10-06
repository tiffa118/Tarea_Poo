package TAREA_POO;

public class Celular {
    //ATRIBUTOS
    String marca;
    String modelo;
    int bateria;

    public Celular(String marca, String modelo, int bateria) {
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria;

    }
    //METODO
    void llamar(String contacto) {
        System.out.println(" llamando a " + contacto + " desde mi " + modelo);

    }
    public void encender() {
        System.out.println("el celular " + marca + " " + modelo + " se ha encendido.");

    }
    public void apagar() {
        System.out.println("el celular " + marca + " " + modelo + " se ha apagado.");
    }
}