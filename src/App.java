public class App {

    public static int potencia(int a, int b) {
        if (b == 0) {
            return 1;
        }
        return a * potencia(a, b - 1);
    }

    public static void main(String[] args) {
        int base = 2;
        int exponente = 5;
        int resultado = potencia(base, exponente);

        System.out.println(base + "^" + exponente + " = " + resultado);
    }
}
