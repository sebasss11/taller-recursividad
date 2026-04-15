public class Ejercicio2_InvertirNumero {
    public static int invertir(int n, int inv) {
        if (n == 0) return inv;
        return invertir(n / 10, inv * 10 + n % 10);
    }

    public static void main(String[] args) {
        System.out.println(invertir(123, 0));
    }
}