/* exemplo de classe Static, recebendo metodos de uma classe que possui metodos estaticos,
sendo assim, basta chamar pelo nome da classe, pois nao preciso de nenhum obj da classe; */

package application;

import util.Calculator;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor do raio: ");
        double raio = sc.nextDouble();

        double c = Calculator.cincunferencia(raio);
        double v = Calculator.volume(raio);

        System.out.printf("Cincunferencia: %.2f%n", c);
        System.out.printf("Volume: %.2f%n", v);
        System.out.printf("PI = %.2f%n", Calculator.PI);

        sc.close();
    }
}