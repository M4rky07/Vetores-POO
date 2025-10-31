package Exericicio_6_POO;

public class VetorPosicao{
    public static void main(String[] args) {
        int[] vetorA = {30, 10, 11, 15, 21, 14, 7, 8, 9, 19};
        int[] vetorB = new int[10];

        for(int i = 0; i < vetorA.length; i++){
            int x = vetorB[i] = vetorA[i] * i;
            System.out.println(x);

        }
    }
}