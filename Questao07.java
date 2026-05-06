import java.util.*;
public class Questao07 {
    public static void main(String[] args) {
        // Criar um número inteiro positivo N
        // Exibir todos os números de 1 a N

        Scanner leitor = new Scanner(System.in);

        System.out.println("Por favor, digite um numero inteiro positivo: ");
        int numero = leitor.nextInt();

        // Variavel declarada
        int i = 1;
        int soma = 0;

        // Regra da condição a ser atendida
        while (i <= numero) {
            soma = soma + i;
            i++;
        }
            System.out.println(soma);
        
           leitor.close();
    }
    
}
    

