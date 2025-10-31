package Exericicio_6_POO;

public class Vetores {
 
    public static void main(String[] args) {
        int [] vetorA = {1,24,3,4,5};
        int [] vetorB = new int[5];
        for(int i = 0; i < vetorA.length; i++){
            int x = vetorB [i] = vetorA [i];
            System.out.println(x);

        }

    }
}