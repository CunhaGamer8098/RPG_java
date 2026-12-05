package Itens.Magias;

public final class PadraoMagia {
    // "A" = attacker (center), "X" = hit cell, "." = empty
    public static int[][] de(String... linhas) {
        int[][] m = new int[linhas.length][];
        for (int i = 0; i < linhas.length; i++) {
            m[i] = new int[linhas[i].length()];
            for (int j = 0; j < m[i].length; j++) {
                char ch = linhas[i].charAt(j);
                m[i][j] = ch == 'X' ? 9 : ch == 'A' ? 2 : 0;
            }
        }
        return m;
    }

    public static int[][] girar(int[][] m, int vezes) {
        int n = m.length;
        for (int k = 0; k < vezes % 4; k++) {
            int[][] t = new int[n][n];
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    t[j][n - 1 - i] = m[i][j];
            m = t;
        }
        return m;
    }
}