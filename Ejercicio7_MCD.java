public class Ejercicio7_MCD {
    public static int mcd(int m, int n) {
        if (n == 0) return m;
        return mcd(n, m % n);
    }

    public static void main(String[] args) {
        System.out.println(mcd(48, 18));
    }
}