import java.util.*;
public class Questao05 {
    public static void main(String[] args) {
        // Programa para ler 3 notas fornecida pelo usuário
        // Calcular a média artiméica das notas e exibir o valor obtido
        // Deverá inormar se o aluno oi Aprovado ou Reprovado
        // Aprovado = 7,0

        Scanner leitor = new Scanner(System.in);

        // informar a variavel média para condição APROVADO
        double media= 7.0;

        System.out.println("Por favor, digite a primeira nota: ");
        double notaA = leitor.nextDouble();

        System.out.println("Por favor, digite a segunda nota: ");
        double notaB = leitor.nextDouble();

        System.out.println("Por favor, digite a terceira nota: ");
        double notaC = leitor.nextDouble();

        double mediaa = (notaA + notaB + notaC)/3;

        System.out.println("O aluno obtve à média aritméica: " + mediaa);

        // Regra da condição a ser atendida

        if(mediaa >= media ) {
            System.out.println("Aprovado");
         } else {
            System.out.println("Vai para recuperação");
            }

            leitor.close();
    }
    
}

    

