import java.util.*;
public class Questao03 {
    public static   void main(String[]args) {
        Scanner leitor = new Scanner(System.in);
    // Esse programa serve para ler 02 números inteiros
    // Será informado plo usuário
    //Exibirá as 4 operações básicas

        System.out.println("Por favor, inseir um número inteiro: ");
        int numero1 = leitor.nextInt();

        System.out.println("Por favor, inseir outro número inteiro: ");
        int numero2 = leitor.nextInt();

        int soma = (numero1 + numero2);
        int subtracao = (numero1 - numero2);
        int multiplicacao = (numero1 * numero2);
        int divisao = (numero1 / numero2);


        System.out.println("O valor da operação adicao: " + soma);
        System.out.println("O valor da operação subtracao: " + subtracao);
        System.out.println("O valor da operação multiplicacao: " + multiplicacao);
        System.out.println("O valor da operação divisao: " + divisao);

        leitor.close();
    }
} 