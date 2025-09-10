// os metodos sao estaticos, pois nao dependem de nenhum obj da classe Calculator

package util;

public class Calculator {

    // final pq o valor nao muda
    public static double PI = 3.14159;

    public static double cincunferencia(double raio) {
        return 2.0 * PI * raio;
    }
    public static double volume(double raio) {
        return 4.0 * PI * raio * raio * raio / 3.0;
    }
}
