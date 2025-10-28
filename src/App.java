public class App {
    public static void main(String[] args) throws Exception {
        long num = Integer.parseInt(System.console().readLine("Introduzca un número entero: "));
        long invertido = 0;
        long suma = 0;

        while (num != 0) {
            invertido = (invertido * 10) + num % 10;
            num /= 10;
        }
        System.out.print("Digitos pares: ");

        while (invertido != 0) {
            long d2 = invertido % 10;
            if (d2 % 2 == 0) {
                System.out.print(d2 + " ");
                suma += d2;
            }
            invertido /= 10;
        }

        System.out.println();
        System.out.println("Suma de los dígitos pares " + suma);
    }
}
