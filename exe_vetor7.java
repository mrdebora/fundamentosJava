public class exe_vetor7 {
    //Ler um vetor A com 10 elementos inteiros correspondentes as idades de um grupo de 
    //pessoas. Escreva um programa que determine e escreva a menor e a maior idades e 
    //suas respetivas posições.
    public static void main(String[] args){
        //vetor A com 10 valores
        int[] vetorA = {142, 401, 80, 22, 21, 41, 192, 168, 10, 1};
        int menorIdade = vetorA[0]; // variável para armazenar a menor idade
        int maiorIdade = vetorA[0]; // variável para armazenar a maior idade
        int posicaoMenor = 0; // variável para armazenar a posição da menor idade
        int posicaoMaior = 0; // variável para armazenar a posição da maior idade

        // percorrer o vetorA e encontrar a menor e maior idades e suas posições
        for (int i = 1; i < vetorA.length; i++){
            if (vetorA[i] < menorIdade) { // verifica se o elemento é menor que a menor idade atual
                menorIdade = vetorA[i]; // atualiza a menor idade
                posicaoMenor = i; // atualiza a posição da menor idade
            }
            if (vetorA[i] > maiorIdade) { // verifica se o elemento é maior que a maior idade atual
                maiorIdade = vetorA[i]; // atualiza a maior idade
                posicaoMaior = i; // atualiza a posição da maior idade
            }
        }
        // imprimir os resultados
        System.out.println("Menor idade: " + menorIdade + " na posição: " + posicaoMenor);
        System.out.println("Maior idade: " + maiorIdade + " na posição: " + posicaoMaior);
    }
    
    
}
