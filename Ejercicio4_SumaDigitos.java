public class Ejercicio4_SumaDigitos {
    public static int suma(int n) {
        if (n == 0) return 0;
        return (n % 10) + suma(n / 10);
    }

    public static void main(String[] args) {
        System.out.println(suma(123));
    }
}