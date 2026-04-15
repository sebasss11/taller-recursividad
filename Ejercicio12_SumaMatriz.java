public class Ejercicio12_SumaMatriz {
    public static int suma(int[][] mat, int i, int j) {
        if (i < 0) return 0;
        if (j < 0) return suma(mat, i - 1, mat[0].length - 1);
        return mat[i][j] + suma(mat, i, j - 1);
    }

    public static void main(String[] args) {
        int[][] mat = {{1,2},{3,4}};
        System.out.println(suma(mat,1,1));
    }
}