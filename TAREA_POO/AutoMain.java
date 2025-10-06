package TAREA_POO;

public class AutoMain {
    public static void main(String[] args) {

        Auto Auto1 = new Auto("suzuki", "across", 5);
        Auto Auto2 = new Auto("toyota", "fortuner", 9);
        Auto Auto3 = new Auto("nissan", "sentra", 8);
        Auto1.frenar();
        System.out.println(" el modelo de mi auto es: " + Auto1.modelo);
        System.out.println("===================================");

        Auto2.acelerar();
        System.out.println("mi auto es: " + Auto2.marca);
        Auto2.informacion( " auto ");

    }
}

