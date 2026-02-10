import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Número 1: "); double n1 = s.nextDouble();
        System.out.print("Número 2: "); double n2 = s.nextDouble();
        System.out.print("Número 3: "); double n3 = s.nextDouble();
        
        double maior = n1, menor = n1;
        
        if (n2 > maior) maior = n2;
        if (n3 > maior) maior = n3;
        
        if (n2 < menor) menor = n2;
        if (n3 < menor) menor = n3;
        
        System.out.println("O maior é: " + maior);
        System.out.println("O menor é: " + menor);
    }
}
