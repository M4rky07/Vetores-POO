package Exericicio_6_POO;

public class VetorDiv {
       public static void main(String[] args) {
        int[] vetorA = {10, 23, 33, 54 , 65, 76, 77,48,89,910};
        int[] vetorB = {1, 2, 3, 4 , 5, 6, 7, 8,9, 10};
        int[] vetorC = new int [10];

        for(int i = 0; i < vetorA.length; i++ ){
            
            int x = vetorC[i] = vetorA[i] / vetorB[i];
            System.out.println(x);

        }
    }
}
