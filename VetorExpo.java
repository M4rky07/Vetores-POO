package Exericicio_6_POO;

public class VetorExpo {
    public static void main(String[] args) {
        int[] vetorA = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
        int[] vetorB = new int[15];

        for(int i = 0 ; i < vetorA.length; i++){

            int x = vetorB[i] = vetorA [i] * vetorA[i];
            System.out.println(x);

        }
    }
}
