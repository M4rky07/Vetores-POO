package Exericicio_6_POO;

public class VetorMultR {
        public static void main(String[] args) {
        int[] vetorA = {1, 2, 3, 4 , 5, 6, 7, 8,9, 10};
        int[] vetorB = {1, 2, 3, 4 , 5, 6, 7, 8,9, 10};
        int[] vetorC = new int [10];

        for(int i = 0; i < vetorA.length; i++ ){
            
            vetorC[i] = vetorA[i] * vetorB[i];
            System.out.println(vetorC[i]);

        }
    }
}
