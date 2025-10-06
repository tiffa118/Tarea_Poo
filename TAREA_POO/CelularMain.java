package TAREA_POO;

public class CelularMain {
    public static void main(String[] args) {

        Celular Celular1 = new Celular("xiaomi", "redmi 13", 80);
        Celular Celular2 = new Celular("samsung", "s24 ultra", 55);
        Celular Celular3 = new Celular("apple", "iphone 13", 0);

        Celular1.llamar("stefany");

        System.out.println("ella tiene un: " + Celular1.marca);
        System.out.println("===========================");

        Celular2.encender();
        System.out.println("el celular " + Celular2.marca + " esta con: " + Celular2.bateria + "%");
        System.out.println("============================");

        Celular3.apagar();
        System.out.println("el celular " + Celular3.marca + " esta con: "  + Celular3.bateria + "%");


    }
}
