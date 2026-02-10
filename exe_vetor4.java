public class exe_vetor4 {
    //Criar um vetor A com 10 elementos inteiros. Implementar um programa que defina e 
    //escreva a soma de todos os elementos armazenados neste vetor. 

    public static void main(String[] args){
        //vetor A com 10 valores
        int[] vetorA = {142, 401, 80, 22, 21, 41, 192, 168, 10, 1};
        int soma = 0; // variável para armazenar a soma dos elementos

        // percorrer o vetorA e somar todos os elementos
        for (int i = 0; i < vetorA.length; i++){
            soma += vetorA[i]; // adiciona o elemento atual à soma
        }
        // imprimir a soma total dos elementos do vetorA
        System.out.println("Soma de todos os elementos no vetorA: " + soma);
    }
}
