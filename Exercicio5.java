import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Salário atual: "); double salario = s.nextDouble();
        
        double percentual;
        if (salario <= 280) {
            percentual = 20;
        } else if (salario <= 700) {
            percentual = 15;
        } else if (salario <= 1500) {
            percentual = 10;
        } else {
            percentual = 5;
        }
        
        double aumento = salario * (percentual / 100);
        double novoSalario = salario + aumento;
        
        System.out.println("Salário antes do aumento: " + salario + "€");
        System.out.println("Percentagem do aumento: " + percentual + "%");
        System.out.println("Valor do aumento: " + aumento + "€");
        System.out.println("Salário com aumento: " + novoSalario + "€");
    }
}
