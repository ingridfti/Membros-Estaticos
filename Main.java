/* exemplo de classe Static, dentro dessa classe, os metodos criados sao obrigatoriamente estaticos,
  se nao, o programa nao roda. */


package application;

import java.util.Locale;
import java.util.Scanner;

public class Main {

    // final pq o valor nao muda
    public static final double PI = 3.14159;

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor do raio: ");
        double raio = sc.nextDouble();

        double c = cincunferencia(raio);
        double v = volume(raio);

        System.out.printf("Cincunferencia: %.2f%n", c);
        System.out.printf("Volume: %.2f%n", v);
        System.out.printf("PI = %.2f%n", PI);

        sc.close();
    }
    public static double cincunferencia(double raio) {
        return 2.0 * PI * raio;
    }
    public static double volume(double raio) {
        return 4.0 * PI * raio * raio * raio / 3.0;
    }
}