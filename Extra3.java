import java.util.Scanner;

public class Extra3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Equação do segundo grau: ax² + bx + c = 0");
        
        System.out.print("Digite o valor de a: ");
        double a = input.nextDouble();
        
        if (a == 0) {
            System.out.println("Não é uma equação do segundo grau!");
            input.close();
            return;
        }
        
        System.out.print("Digite o valor de b: ");
        double b = input.nextDouble();
        
        System.out.print("Digite o valor de c: ");
        double c = input.nextDouble();
        
        // Calcular o delta (discriminante)
        double delta = (b * b) - (4 * a * c);
        
        System.out.println("\nDelta = " + delta);
        
        if (delta < 0) {
            System.out.println("A equação não possui raízes reais.");
        } else if (delta == 0) {
            double x = -b / (2 * a);
            System.out.println("A equação possui apenas uma raiz real:");
            System.out.printf("x = %.2f\n", x);
        } else {
            double x1 = (-b + Math.sqrt(delta)) / (2 * a);
            double x2 = (-b - Math.sqrt(delta)) / (2 * a);
            System.out.println("A equação possui duas raízes reais:");
            System.out.printf("x1 = %.2f\n", x1);
            System.out.printf("x2 = %.2f\n", x2);
        }
        
        input.close();
    }
}
