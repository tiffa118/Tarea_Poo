package TAREA_POO;

public class RelojMain {
    public static void main(String[] args) {

        Reloj Reloj1 = new Reloj("Casio", "Digital", 8);
        Reloj Reloj2 = new Reloj("Rolex", "Analógico", 3);
        Reloj Reloj3 = new Reloj("Samsung", "Smartwatch", 10);
        Reloj1.most_Hora();
        System.out.println("el reloj es:" + Reloj1.marca);
        System.out.println("======================================");

        Reloj2.Cam_Hora(9);
        System.out.println("el reloj " + Reloj2.marca + " es: " + Reloj2.tipo);
        System.out.println("=========================================");

        Reloj3.informacion();
        System.out.println("la informacion del " + Reloj3.marca + " es recomendada ") ;
    }
}
