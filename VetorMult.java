package Exericicio_6_POO;

public class VetorMult {
    public static void main(String[] args) {
        int[] vetorA = {21,22,23,24,25,26,27,28};
        int[] vetorB = new int [8];
        for( int i = 0; i < vetorA.length; i++){
            int x = vetorB [i] = vetorA [i] * 2;
            System.out.println(x);
        }
    }
}
