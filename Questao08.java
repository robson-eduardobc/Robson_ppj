public class Questao08 {
    public static void main(String[] args) {

        // O código abaixo realiza a soma do número 1 dez vezes
        // O valor exibido será 10

         int soma = 0;
        
        for(int i= 1; i <= 10; i++) {
            soma = i;
        }
        System.out.println(soma);

        // Novo código com a soma de todos os números de 1 a 10

        int soma2 = 0;
        
        for(int i= 1; i <= 10; i++) {
            soma2 = soma2 + i;
        }
        System.out.println(soma2);


    }
}
