import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Definir o tamanho do vetor (n) e preencher com valores do console
        System.out.print("Digite a quantidade de números do vetor: ");
        int n = input.nextInt();

        int[] numeros = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            numeros[i] = input.nextInt();
        }

        // 2. Ordenar o vetor utilizando Bubble Sort (ordem crescente)
        for (int i = 0; i < numeros.length - 1; i++) {
            for (int j = 0; j < numeros.length - 1 - i; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    int temp = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temp;
                }
            }
        }

        System.out.print("\nVetor ordenado: ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();

        // Limpar o buffer do teclado antes de ler a String
        input.nextLine();

        // 3. Receber um nome e contar a quantidade de vogais usando um vetor de char
        System.out.print("\nDigite um nome: ");
        String nome = input.nextLine();

        char[] letras = nome.toLowerCase().toCharArray();
        int contadorVogais = 0;

        for (int i = 0; i < letras.length; i++) {
            char c = letras[i];
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' ||
                c == 'á' || c == 'à' || c == 'â' || c == 'ã' ||
                c == 'é' || c == 'ê' ||
                c == 'í' ||
                c == 'ó' || c == 'ô' || c == 'õ' ||
                c == 'ú' ) {
                contadorVogais++;
            }
        }

        System.out.println("O nome \"" + nome + "\" possui " + contadorVogais + " vogal(is).");

        input.close();
    }
}