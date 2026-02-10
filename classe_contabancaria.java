import java.util.Scanner;
import java.util.Locale;

//O Locale define as configurações regionais do programa, como:
//Separador decimal: No Brasil usamos vírgula (2,5), nos EUA usam ponto (2.5)
//Separador de milhares: No Brasil usamos ponto (1.000), nos EUA usam vírgula (1,000)
//Formato de datas: No Brasil é dd/mm/aaaa, nos EUA é mm/dd/yyyy
//Símbolos de moeda: R$, $, etc.

public class classe_contabancaria {   
    // Atributos privados = ninguem de fora pode alterar
    private String titular;
    private double saldo;

    // Construtor: é usado pra criar a conta com dados inicias
    public classe_contabancaria(String titular, double saldoInicial){
        this.titular = titular; // "this" se refere ao objeto atual
        this.saldo = saldoInicial;
    }

    // Método para depositar dinheiro
    public void depositar(double valor){
        if (valor > 0){
            this.saldo +=valor; // Aumenta o saldo
            System.out.printf("Depósito de $%.2f realizado com sucesso.%n", valor);
        }
    }
    
    // Método para sacar dinheiro
    public void sacar(double valor){
        if (valor > 0 && valor <= this.saldo){
            this.saldo -= valor; // Diminui o saldo
            System.out.printf("Saque de $%.2f realizado com sucesso.%n", valor);
        } else {
            System.out.println("Saldo insuficiente para saque.");
        }
    }

    // Método para consultar o saldo
    public void exibirSaldo(){
        System.out.println("Titular:" + this.titular);
        System.out.printf("Saldo atual: $%.2f%n", this.saldo);
        System.out.println("=".repeat(30));
    }

    // Método main para testar a classe
    public static void main(String[] args){
        // Criar uma conta
        Scanner snome = new Scanner(System.in).useLocale(Locale.US);
        System.out.print("Nome do titular da conta: ");
        String nomeTitular = snome.nextLine();
        System.out.print("Saldo inicial: ");
        double saldoInicial = snome.nextDouble();

        classe_contabancaria conta = new classe_contabancaria(nomeTitular, saldoInicial);
        conta.exibirSaldo();
        // Realizar um depósito
        Scanner sdeposit = new Scanner(System.in).useLocale(Locale.US);
        System.out.print("Valor para depósito: ");
        double valorDeposito = sdeposit.nextDouble();
        conta.depositar(valorDeposito);
        conta.exibirSaldo();
        // Realizar um saque
        Scanner ssaque = new Scanner(System.in).useLocale(Locale.US);
        System.out.print("Valor para saque: ");
        double valorSaque = ssaque.nextDouble();
        conta.sacar(valorSaque);
        conta.exibirSaldo();

        snome.close();
        sdeposit.close();
        ssaque.close();
        
    }
}
