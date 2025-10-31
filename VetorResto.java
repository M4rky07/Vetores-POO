package Exericicio_6_POO;

public class VetorResto {

    public static void main(String[] args) {
        int[] vetorA = {32, 12, 10, 18, 20, 14, 8, 10, 25, 24};
        int[] vetorB = new int[10];

        for(int i = 0; i < vetorA.length; i++) {

            int x = vetorB[i] = vetorA[i] % 2;
            System.out.println(x);

        }
    }
    
}
