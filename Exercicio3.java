import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Receber um nome do usuário
        System.out.print("Digite um nome: ");
        String nome = scanner.nextLine();

        // 2. Converter o nome para um vetor de caracteres
        char[] letras = nome.toCharArray();

        // 3. Inverter o vetor usando uma variável auxiliar
        int inicio = 0;
        int fim = letras.length - 1;

        while (inicio < fim) {
            char temp = letras[inicio];
            letras[inicio] = letras[fim];
            letras[fim] = temp;

            inicio++;
            fim--;
        }

        // 4. Exibir o nome invertido
        System.out.print("Nome invertido: ");
        for (int i = 0; i < letras.length; i++) {
            System.out.print(letras[i]);
        }
        System.out.println();

        scanner.close();
    }
}