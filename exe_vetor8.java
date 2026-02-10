public class exe_vetor8 {
    //Criar um vetor A com 5 elementos inteiros. Escreva um programa que imprima a 
    //tabuada de cada um dos elementos do vetor A.
    public static void main(String[] args){
        //vetor A com 5 valores
        int[] vetorA = {2, 3, 4, 5, 6};

        // percorrer o vetorA e imprimir a tabuada de cada elemento
        for (int i = 0; i < vetorA.length; i++){
            System.out.println("Tabuada do " + vetorA[i] + ":");
            for (int j = 1; j <= 10; j++){
                System.out.println(vetorA[i] + " x " + j + " = " + (vetorA[i] * j));
            }
            System.out.println(); // linha em branco para separar as tabuadas
        }
    }
}
