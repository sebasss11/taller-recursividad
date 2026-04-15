public class Ejercicio11_SumaArreglo {
    public static int suma(int[] arr, int n) {
        if (n == 0) return 0;
        return arr[n - 1] + suma(arr, n - 1);
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        System.out.println(suma(arr, arr.length));
    }
}