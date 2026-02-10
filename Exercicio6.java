import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Lado 1: "); double lado1 = s.nextDouble();
        System.out.print("Lado 2: "); double lado2 = s.nextDouble();
        System.out.print("Lado 3: "); double lado3 = s.nextDouble();
        
        // Verifica se forma um triângulo
        if (lado1 + lado2 > lado3 && lado1 + lado3 > lado2 && lado2 + lado3 > lado1) {
            System.out.println("Os valores formam um triângulo.");
            
            if (lado1 == lado2 && lado2 == lado3) {
                System.out.println("Triângulo equilátero");
            } else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
                System.out.println("Triângulo isósceles");
            } else {
                System.out.println("Triângulo escaleno");
            }
        } else {
            System.out.println("Os valores NÃO formam um triângulo.");
        }
    }
}
