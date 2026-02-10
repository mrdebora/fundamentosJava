import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double numero, menor = Double.MAX_VALUE, maior = Double.MIN_VALUE;
        boolean primeiroNumero = true;

        System.out.println("Digite números positivos (número negativo para encerrar):");

        while (true) {
            System.out.print("Digite um número: ");
            numero = input.nextDouble();

            if (numero < 0) {
                break;
            }

            if (primeiroNumero) {
                menor = numero;
                maior = numero;
                primeiroNumero = false;
            } else {
                if (numero < menor) {
                    menor = numero;
                }
                if (numero > maior) {
                    maior = numero;
                }
            }
        }

        if (!primeiroNumero) {
            System.out.println("\n--- Resultado ---");
            System.out.println("Menor número: " + menor);
            System.out.println("Maior número: " + maior);
        } else {
            System.out.println("Nenhum número positivo foi digitado.");
        }

        input.close();
    }
}
