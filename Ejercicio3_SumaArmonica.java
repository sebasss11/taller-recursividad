public class Ejercicio3_SumaArmonica {
    public static double suma(int n) {
        if (n == 1) return 1;
        return (1.0 / n) + suma(n - 1);
    }

    public static void main(String[] args) {
        System.out.println(suma(4));
    }
}