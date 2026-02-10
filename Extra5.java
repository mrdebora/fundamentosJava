import java.util.Scanner;

public class Extra5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double precoDiesel = 1.90;
        double precoGasolina = 2.50;
        
        System.out.print("Digite o número de litros: ");
        double litros = input.nextDouble();
        
        System.out.print("Digite o tipo de combustível (D - Diesel, G - Gasolina): ");
        char tipo = input.next().charAt(0);
        
        double valorTotal = 0;
        double desconto = 0;
        
        if (tipo == 'D' || tipo == 'd') {
            valorTotal = litros * precoDiesel;
            
            if (litros <= 20) {
                desconto = valorTotal * 0.03;
            } else {
                desconto = valorTotal * 0.05;
            }
            
        } else if (tipo == 'G' || tipo == 'g') {
            valorTotal = litros * precoGasolina;
            
            if (litros <= 20) {
                desconto = valorTotal * 0.04;
            } else {
                desconto = valorTotal * 0.06;
            }
            
        } else {
            System.out.println("Tipo de combustível inválido!");
            input.close();
            return;
        }
        
        double valorFinal = valorTotal - desconto;
        
        System.out.println("\n=== Recibo ===");
        System.out.printf("Valor sem desconto: %.2f €\n", valorTotal);
        System.out.printf("Desconto: %.2f €\n", desconto);
        System.out.printf("Valor a pagar: %.2f €\n", valorFinal);
        
        input.close();
    }
}
