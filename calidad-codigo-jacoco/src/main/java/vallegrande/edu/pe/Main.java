package vallegrande.edu.pe;

public class Main {

    private static final String MENSAJE_BIENVENIDA = "Hello and welcome!";

    public static void main(String[] args) {
        imprimirBienvenida();
        imprimirSecuencia(1, 5);
    }

    private static void imprimirBienvenida() {
        System.out.print(MENSAJE_BIENVENIDA);
    }

    private static void imprimirSecuencia(int inicio, int fin) {
        for (int i = inicio; i <= fin; i++) {
            System.out.println("i = " + i);
        }
    }
}