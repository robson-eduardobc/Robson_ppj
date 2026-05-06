import java.util.*;
public class Questao06 {
    public static void main(String[] args) {
        // Criar um número inteiro positivo N
        // Exibir todos os números de 1 a N

        Scanner leitor = new Scanner(System.in);

        System.out.println("Por favor, digite um numero inteiro: ");
        int numero = leitor.nextInt();

        // Variavel declarada
        int i = 1;

        // Regra da condição a ser atendida
        while (i <= numero) {
            System.out.println(i);
            i++;
        }
           leitor.close();
    }
    
}
