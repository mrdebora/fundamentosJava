import java.util.Scanner;

public class Exercicio9 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Quantidade de morangos (Kg): "); double morangos = s.nextDouble();
        System.out.print("Quantidade de maçãs (Kg): "); double macas = s.nextDouble();
        
        double precoMorango, precoMaca;
        
        // Preço dos morangos
        if (morangos <= 5) {
            precoMorango = 2.50;
        } else {
            precoMorango = 2.20;
        }
        
        // Preço das maçãs
        if (macas <= 5) {
            precoMaca = 1.80;
        } else {
            precoMaca = 1.50;
        }
        
        double valorMorangos = morangos * precoMorango;
        double valorMacas = macas * precoMaca;
        double total = valorMorangos + valorMacas;
        
        // Aplicar desconto se comprar mais de 8Kg ou valor > 25€
        double kgTotal = morangos + macas;
        if (kgTotal > 8 || total > 25) {
            total = total * 0.90; // 10% de desconto
        }
        
        System.out.printf("Valor a pagar: %.2f€%n", total);
    }
}
