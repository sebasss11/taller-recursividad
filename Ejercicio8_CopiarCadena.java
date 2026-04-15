public class Ejercicio8_CopiarCadena {
    public static String copiar(String s) {
        if (s.isEmpty()) return "";
        return s.charAt(0) + copiar(s.substring(1));
    }

    public static void main(String[] args) {
        System.out.println(copiar("Hola"));
    }
}