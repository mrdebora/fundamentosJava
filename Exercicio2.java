import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Nota 1: "); double nota1 = s.nextDouble();
        System.out.print("Nota 2: "); double nota2 = s.nextDouble();
        
        double media = (nota1 + nota2) / 2;
        
        if (media < 0 || media > 20) {
            System.out.println("Média Inválida");
        } else if (media == 20) {
            System.out.println("Aprovado com Distinção");
        } else if (media >= 10) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }
    }
}
