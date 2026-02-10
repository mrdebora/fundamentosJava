public class exe_vetor5 {

    //Criar um vetor A com 10 elementos inteiros. Implementar um programa que 
    //determine a soma dos elementos armazenados neste vetor que são múltiplos de 5. 
    public static void main(String[] args){
        //vetor A com 10 valores
        int[] vetorA = {142, 401, 80, 22, 21, 41, 192, 168, 10, 1};
        int somaMultiplos5 = 0; // variável para armazenar a soma dos múltiplos de 5

        // percorrer o vetorA e somar os elementos que são múltiplos de 5
        for (int i = 0; i < vetorA.length; i++){
            if (vetorA[i] % 5 == 0) { // verifica se o elemento é múltiplo de 5 se o resto da divisão por 5 for igual a 0, então é múltiplo de 5
                somaMultiplos5 += vetorA[i]; // adiciona o elemento atual à soma dos múltiplos de 5
            }
        }   
        // imprimir a soma total dos elementos do vetorA que são múltiplos de 5
        System.out.println("Soma dos elementos múltiplos de 5 no vetorA: " + somaMultiplos5);

    }
        


}
