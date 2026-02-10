import java.util.Scanner;

public class Extra2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite o primeiro número: ");
        double num1 = input.nextDouble();
        
        System.out.print("Digite o segundo número: ");
        double num2 = input.nextDouble();
        
        System.out.print("Digite o terceiro número: ");
        double num3 = input.nextDouble();
        
        double maior, meio, menor;
        
        // Determinar a ordem decrescente
        if (num1 >= num2 && num1 >= num3) {
            maior = num1;
            if (num2 >= num3) {
                meio = num2;
                menor = num3;
            } else {
                meio = num3;
                menor = num2;
            }
        } else if (num2 >= num1 && num2 >= num3) {
            maior = num2;
            if (num1 >= num3) {
                meio = num1;
                menor = num3;
            } else {
                meio = num3;
                menor = num1;
            }
        } else {
            maior = num3;
            if (num1 >= num2) {
                meio = num1;
                menor = num2;
            } else {
                meio = num2;
                menor = num1;
            }
        }
        
        System.out.println("\nOrdem decrescente: " + maior + ", " + meio + ", " + menor);
        
        input.close();
    }
}
