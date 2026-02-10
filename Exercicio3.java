import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Número 1: "); double n1 = s.nextDouble();
        System.out.print("Número 2: "); double n2 = s.nextDouble();
        System.out.print("Número 3: "); double n3 = s.nextDouble();
        
        double maior = n1;
        if (n2 > maior) maior = n2;
        if (n3 > maior) maior = n3;
        
        System.out.println("O maior é: " + maior);
    }
}
