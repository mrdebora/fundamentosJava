public class exe_vetor6 {
    //Criar um vetor A com 10 elementos inteiros. Escrever um programa que calcule e escreva: 
    //a. a soma de elementos armazenados neste vetor que são inferiores a 15; 
    //. a quantidade de elementos armazenados no vetor que são iguais a 15;  
    //c. a média dos elementos armazenados no vetor que são superiores a 15.

    public static void main(String[] args){
        //vetor A com 10 valores
        int[] vetorA = {142, 401, 80, 22, 21, 41, 192, 168, 10, 1};
        int somaInferiores15 = 0; // variável para armazenar a soma dos elementos inferiores a 15
        int countIgual15 = 0; // contador para elementos iguais a 15
        int somaSuperiores15 = 0; // variável para armazenar a soma dos elementos superiores a 15
        int countSuperiores15 = 0; // contador para elementos superiores a 15

        // percorrer o vetorA e calcular as somas e contagens necessárias
        for (int i = 0; i < vetorA.length; i++){
            if (vetorA[i] < 15) { // verifica se o elemento é inferior a 15
                somaInferiores15 += vetorA[i]; // adiciona o elemento à soma dos inferiores a 15
            } else if (vetorA[i] == 15) { // verifica se o elemento é igual a 15
                countIgual15++; // incrementa o contador de elementos iguais a 15
            } else { // caso contrário, o elemento é superior a 15
                somaSuperiores15 += vetorA[i]; // adiciona o elemento à soma dos superiores a 15
                countSuperiores15++; // incrementa o contador de elementos superiores a 15
            }
        }
        // calcular a média dos elementos superiores a 15
        double mediaSuperiores15 = countSuperiores15 > 0 ? (double) somaSuperiores15 / countSuperiores15 : 0;

        // imprimir os resultados
        System.out.println("Soma dos elementos inferiores a 15: " + somaInferiores15);
        System.out.println("Quantidade de elementos iguais a 15: " + countIgual15);
        System.out.println("Média dos elementos superiores a 15: " + mediaSuperiores15);
    }


}
