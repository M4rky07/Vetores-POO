package Exericicio_6_POO;

public class VetorPares {
    public static void main(String[] args) {
        int [] vetorA = {20, 4, 6, 9, 43, 56, 12, 85, 76, 14};
        int [] vetorB = new int [10];
        int cont = 0;
         for(int i = 0; i < vetorA.length; i++){
            if(vetorA[i] % 2 == 0 ){
               vetorB[i] = vetorA[i];
               cont ++;
            }


         }

System.out.println("Números pares:");
    for(int i = 0; i < cont; i++){
        System.out.print(vetorB[i] + " ");
}    
    }
}
