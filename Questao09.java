import java.util.*;
public class Questao09 {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);
        int maximo = Integer.MIN_VALUE;
        int minimo = Integer.MAX_VALUE;



       int [] numeros =  new int [10];
        for( int i= 0; i < numeros.length; i++) {
        System.out.println("Por favor, digite numero: " + (i+1));
         numeros[i] = leitor.nextInt();  
        
         if(numeros[i] > maximo) {
            maximo = numeros[i];
         }

         if(numeros[i] < minimo) {
            minimo =numeros[i];
         }
        
         }

         System.out.println("O valor maximo é : " + maximo);
         System.out.println("O valor minimo é : " + minimo);

        leitor.close();
    }

    
}
