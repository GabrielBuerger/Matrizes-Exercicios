import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Definir o tamanho do vetor (n) e preencher com valores do console
        System.out.print("Digite a quantidade de números do vetor: ");
        int tamanho = scanner.nextInt();

        int[] numeros = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            numeros[i] = scanner.nextInt();
        }

        // 2. Percorrer e alterar cada posição conforme a regra de paridade
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                numeros[i] = numeros[i] * 2;
            } else {
                numeros[i] = (int) Math.pow(numeros[i], 2);
            }
        }

        // 3. Exibir o conteúdo do novo vetor
        System.out.print("\nVetor alterado: ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();

        scanner.close();
    }
}
