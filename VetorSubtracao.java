package Exericicio_6_POO;

public class VetorSubtracao {
        public static void main(String[] args) {
        int[] vetorB = {1, 2, 3, 4 , 5, 6, 7, 8,9, 10};
        int[] vetorA = {100, 30, 900, 60 , 40, 62, 75, 88,91, 101};
        int[] vetorC = new int [10];

        for(int i = 0; i < vetorA.length; i++ ){
            
            int x = vetorC[i] = vetorA[i] - vetorB[i];
            System.out.println(x);

        }
    }

}
