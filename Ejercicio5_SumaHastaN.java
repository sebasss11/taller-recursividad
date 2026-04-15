public class Ejercicio5_SumaHastaN {
    public static int suma(int n) {
        if (n == 0) return 0;
        return n + suma(n - 1);
    }

    public static void main(String[] args) {
        System.out.println(suma(5));
    }
}