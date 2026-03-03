import java.util.Random;

public class BuscarPadrao {
    public static void main(String[] args) {

        int M = 6;
        int N = 6;

        int[][] imagem = new int[M][N];
        int[][] padrao = {
                {1,0,1},
                {0,1,0},
                {1,0,1}
        };

        Random rand = new Random();

        // Popular imagem com 0 e 1
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                imagem[i][j] = rand.nextInt(2);
            }
        }

        int contador = 0;

        for (int i = 0; i <= M - 3; i++) {
            for (int j = 0; j <= N - 3; j++) {

                boolean encontrado = true;

                for (int x = 0; x < 3; x++) {
                    for (int y = 0; y < 3; y++) {
                        if (imagem[i + x][j + y] != padrao[x][y]) {
                            encontrado = false;
                        }
                    }
                }

                if (encontrado) {
                    contador++;
                }
            }
        }
        System.out.println("Imagem:");

        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(imagem[i][j] + " ");
            }
            System.out.println(); // quebra de linha
        }

        System.out.println("O padrão apareceu " + contador + " vez(es).");
    }

}