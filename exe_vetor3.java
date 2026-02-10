public class exe_vetor3 {
    //Criar um vetor A com 10 elementos inteiros. Implementar um programa que defina e 
    //escreva a quantidade de elementos armazenados neste vetor que são pares. 
    public static void main(String[] args){
        //vetor A com 10 valores
        int[] vetorA = {142, 401, 80, 22, 21, 41, 192, 168, 10, 1};
        int countPares = 0; // contador para elementos pares

        // percorrer o vetorA e contar quantos elementos são pares
        for (int i = 0; i < vetorA.length; i++){
            if (vetorA[i] % 2 == 0) { // verifica se o elemento é par se restao da divisão por 2 for igual a 0, então é par
                countPares++; // incrementa o contador de pares
            }
        }
        // imprimir a quantidade de elementos pares encontrados
        System.out.println("Quantidade de elementos pares no vetorA: " + countPares);
    }

    
}
