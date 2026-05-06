import java.util.*;
public class Questao04 {
    public static void main(String[] args) {
        // Esse programa irá ler a idade deverá informa se ela é maior ou menor d idade
        // Para maior idade >= 18

        Scanner leitor = new Scanner(System.in);

        // informar a variavel declarada
        int idade = 18;

        System.out.println("Por favor, digite a sua idade: ");
        int usuario = leitor.nextInt();

        // Regra da condição a ser atendida

        if(usuario >= idade) {
            System.out.println("Maior de idade");
         } else {
            System.out.println("Menor de idade");
            }

            leitor.close();
    }
    
}
