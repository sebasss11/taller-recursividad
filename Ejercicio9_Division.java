public class Ejercicio9_Division {
    public static int division(int a, int b) {
        if (a < b) return 0;
        return 1 + division(a - b, b);
    }

    public static void main(String[] args) {
        System.out.println(division(10, 2));
    }
}