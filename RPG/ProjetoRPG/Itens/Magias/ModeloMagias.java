package Itens.Magias;

import Itens.Armas.PadraoAtaque;

public enum ModeloMagias {
    M1(PadraoMagia.de(
            ".....X.....",
                    ".....X.....",
                    ".....X.....",
                    ".....X.....",
                    ".....X.....",
                    ".....X.....",
                    ".....X.....",
                    ".....X.....",
                    ".....X.....",
                    ".....X.....",
                    ".....A....."
            ),PadraoMagia.de(
            ".....X.....",
                    "....XXX....",
                    "...XXXXX...",
                    "....XXX....",
                    ".....X.....",
                    ".....X.....",
                    ".....X.....",
                    ".....A.....",
                    "...........",
                    "...........",
                    "...........")),
    M2(PadraoMagia.de(
            "...........",
            "...........",
            "...........",
            "...........",
            ".....X.....",
            "....XAX....",
            ".....X.....",
            "...........",
            "...........",
            "...........",
            "..........."
    ),PadraoMagia.de(
            "...........",
            "...........",
            ".....X.....",
            "....XXX....",
            "...XXXXX...",
            "..XXXAXXX..",
            "...XXXXX...",
            "....XXX....",
            ".....X.....",
            "...........",
            "...........")),
    M3(PadraoMagia.de(
            "...........",
            "...........",
            "...........",
            "...X.X.X...",
            "....XXX....",
            "...XXAXX...",
            "....XXX....",
            "...X.X.X...",
            "...........",
            "...........",
            "..........."
    ),PadraoMagia.de(
            "...........",
            "...........",
            "...........",
            "....XXX....",
            "...XXXXX...",
            "...XXAXX...",
            "...XXXXX...",
            "....XXX....",
            "...........",
            "...........",
            "...........")),
    M4(PadraoMagia.de(
            "...........",
                    "...........",
                    "...........",
                    "...........",
                    "...........",
                    ".....A.....",
                    "...........",
                    "...........",
                    "...........",
                    "...........",
                    "..........."
    ),PadraoMagia.de(
            "...........",
                    "...........",
                    "...........",
                    ".....X.....",
                    "....X.X....",
                    "...X.A.X...",
                    "....X.X....",
                    ".....X.....",
                    "...........",
                    "...........",
                    "...........")),

    ;

    public final int[][] leve, pesada;
    ModeloMagias(int[][] leve, int[][] pesada) { this.leve = leve; this.pesada = pesada; }

    public int[][] getLeve() {
        return copiarMatriz(leve);
    }

    public int[][] getPesada() {
        return copiarMatriz(pesada);
    }

    private int[][] copiarMatriz(int[][] original) {
        int[][] copia = new int[original.length][];

        for (int i = 0; i < original.length; i++) {
            copia[i] = original[i].clone();
        }

        return copia;
    }
}
