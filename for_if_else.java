public class for_if_else {
    public static void main(String[] args) {
        // o laço começa em 1 e vai até 20, e a cada iteração, o valor de i é incrementado em 1 quando i é menor ou igual a 20 ele imprime e para quando i for maior que 20
        for (int i = 1; i <=20; i++){
            // o % pegar o resto da divisão
            // se o resto da divisão de i por 2 for igual a 0, então i é par, caso contrário, i é ímpar 
            if (i % 2 == 0) {
                System.out.println(i + " é par");
            } else {
                System.out.println(i + " é impar");    
            }
        }
    }
}
