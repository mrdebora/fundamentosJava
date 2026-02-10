import java.util.Scanner;

public class CalculoSalario {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        char encerrar = 'n';
        int cod;
        double numHoras, salarioTotal, extra, valorHora = 20.00, valorExtra = 30.00;

        while (encerrar != 'S' && encerrar != 's') {
            System.out.print("Digite o código do trabalhador: ");
            cod = input.nextInt();

            System.out.print("Digite o número de horas trabalhadas: ");
            numHoras = input.nextDouble();

            if (numHoras > 50) {
                extra = (numHoras - 50) * valorExtra;
                salarioTotal = (50 * valorHora) + extra;
            } else {
                extra = 0;
                salarioTotal = numHoras * valorHora;
            }

            System.out.println("--- Relatório de Pagamento ---");
            System.out.println("Código: " + cod);
            System.out.printf("Salário Excedente: %.2f €\n", extra);
            System.out.printf("Salário Total: %.2f €\n", salarioTotal);
            System.out.println("------------------------------");

            System.out.print("Deseja encerrar o programa? (S/N): ");
            encerrar = input.next().charAt(0);
        }

        System.out.println("Programa encerrado.");
        input.close();
    }
}
