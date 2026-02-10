import java.util.Scanner;

public class Extra4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int respostasPositivas = 0;
        
        System.out.println("=== Investigação Criminal ===\n");
        
        System.out.print("Telefonou para a vítima? (S/N): ");
        char resp1 = input.next().charAt(0);
        if (resp1 == 'S' || resp1 == 's') {
            respostasPositivas++;
        }
        
        System.out.print("Esteve no local do crime? (S/N): ");
        char resp2 = input.next().charAt(0);
        if (resp2 == 'S' || resp2 == 's') {
            respostasPositivas++;
        }
        
        System.out.print("Mora perto da vítima? (S/N): ");
        char resp3 = input.next().charAt(0);
        if (resp3 == 'S' || resp3 == 's') {
            respostasPositivas++;
        }
        
        System.out.print("Devia para a vítima? (S/N): ");
        char resp4 = input.next().charAt(0);
        if (resp4 == 'S' || resp4 == 's') {
            respostasPositivas++;
        }
        
        System.out.print("Já trabalhou com a vítima? (S/N): ");
        char resp5 = input.next().charAt(0);
        if (resp5 == 'S' || resp5 == 's') {
            respostasPositivas++;
        }
        
        System.out.println("\n=== Classificação ===");
        
        if (respostasPositivas == 2) {
            System.out.println("Suspeita");
        } else if (respostasPositivas >= 3 && respostasPositivas <= 4) {
            System.out.println("Cúmplice");
        } else if (respostasPositivas == 5) {
            System.out.println("Assassino");
        } else {
            System.out.println("Inocente");
        }
        
        input.close();
    }
}
