import java.util.Scanner;

public class Extra1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite o preço do produto 1: ");
        double preco1 = input.nextDouble();
        
        System.out.print("Digite o preço do produto 2: ");
        double preco2 = input.nextDouble();
        
        System.out.print("Digite o preço do produto 3: ");
        double preco3 = input.nextDouble();
        
        double maisBarato = preco1;
        int produto = 1;
        
        if (preco2 < maisBarato) {
            maisBarato = preco2;
            produto = 2;
        }
        
        if (preco3 < maisBarato) {
            maisBarato = preco3;
            produto = 3;
        }
        
        System.out.println("\nVocê deve comprar o produto " + produto);
        System.out.printf("Preço: %.2f €\n", maisBarato);
        
        input.close();
    }
}
