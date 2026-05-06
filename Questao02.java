import java.util.*;
public class Questao02 {
    public static   void main(String[]args) {
        Scanner leitor = new Scanner(System.in);
    // Ler o nome do usuário e exiir uma saudação

        System.out.println("Por favor, digite o seu nome: ");
        String usuario = leitor.nextLine();

        System.out.println("Ola, " + usuario);
        

        leitor.close();
    }
} 