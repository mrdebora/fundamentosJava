public class exe_vetor2 {
    public static void main(String[] args){
        //vetor A com 8 valores
        int[] vetorA = {142, 401, 80, 22, 21, 41, 192, 168};

        //criar o vetorB com os mesmos valores do vetorA usando um loop
        // e a funçao length para determinar o tamanho do vetorA
        // vetorB[i] = vetorA[i] * 2; // multiplicar cada elemento do vetorA por 2 e armazenar no vetorB
        int[] vetorB = new int[vetorA.length];
        for (int i = 0; i < vetorA.length; i++){
            vetorB[i] = vetorA[i] * 2;
        }   
        //imprimir os valores do vetorB ao lado do vetorA usando um loop
        System.out.println("Vetor A  | Vetor B");
        for (int i = 0; i < vetorA.length; i++){
            System.out.println(vetorA[i] + "   \t     " + vetorB[i]);
        }   
       

    }
    
}
