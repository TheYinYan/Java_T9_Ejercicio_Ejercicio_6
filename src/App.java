public class App {
    public static void main(String[] args) throws Exception {
        Tiempo t1 = new Tiempo(1, 20, 30);
        Tiempo t2 = new Tiempo(0, 30, 40);
        Tiempo t3 = new Tiempo(1, 0, 0);
        System.out.println(t1 + " + " + t2 + " = " + new Tiempo(t1.suma(t2.segundos)));
        System.out.println(t2 + " - " + t3 + " = " + new Tiempo(t2.resta(t3.segundos)));
    }
}
