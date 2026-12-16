public class Exercicio4 {
    public static void main(String[] args) {
        // 1 e 2. Criação e preenchimento manual de uma matriz 3x3 de números inteiros
        int[][] matriz = {
            {10, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
        };

        // 3. Percorrer com loops e imprimir linha por linha no console
        for (int linha = 0; linha < matriz.length; linha++) {
            for (int coluna = 0; coluna < matriz[linha].length; coluna++) {
                System.out.print(matriz[linha][coluna] + " ");
            }
            System.out.println();
        }
    }
}
