import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Número 1: "); double n1 = s.nextDouble();
        System.out.print("Número 2: "); double n2 = s.nextDouble();
        
        if (n1 > n2) System.out.println("O maior é: " + n1);
        else System.out.println("O maior é: " + n2);
    }
}