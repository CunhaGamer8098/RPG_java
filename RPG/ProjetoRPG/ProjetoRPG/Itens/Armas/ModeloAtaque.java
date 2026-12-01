package Itens.Armas;

import Itens.Armas.PadraoAtaque;

public enum ModeloAtaque {
    M1(PadraoAtaque.de(
    ".....",
            "..X..",
            "..A..",
            ".....",
            "....."),
            PadraoAtaque.de(
            ".....",
                    "..XX.",
                    "..A..",
                    ".....",
                    ".....")),
    M2(PadraoAtaque.de(
    ".....",
            ".X.X.",
            "..A..",
            ".....",
            "....."),
            PadraoAtaque.de(
            ".....",
                    ".XXX.",
                    "..A..",
                    ".....",
                    ".....")),
    M3(PadraoAtaque.de(
    "..X..",
            "..X..",
            "..A..",
            ".....",
            "....."),
            PadraoAtaque.de(
            "..XXX",
                    "..XX.",
                    "..A..",
                    ".....",
                    ".....")),
    M4(PadraoAtaque.de(
    "..XX.",
            "..XX.",
            "..A..",
            ".....",
            "....."),
            PadraoAtaque.de(
            ".....",
                    ".XXX.",
                    ".XAX.",
                    ".XXX.",
                    ".....")),
    M5(PadraoAtaque.de(
    "..XX.",
            "..X..",
            "..A..",
            ".....",
            "....."),
            PadraoAtaque.de(
            ".XXX.",
                    "..XX.",
                    "..A..",
                    ".....",
                    ".....")),
    M6(PadraoAtaque.de(
    ".....",
            "..X..",
            "..A..",
            ".....",
            "....."),
            PadraoAtaque.de(
            ".....",
                    "..X..",
                    ".XAX.",
                    "..X..",
                    ".....")),
    M7(PadraoAtaque.de(
    ".....",
            "..X..",
            "..A..",
            ".....",
            "....."),
            PadraoAtaque.de(
            ".....",
                    "..X..",
                    "..A..",
                    ".....",
                    ".....")),
    M8(PadraoAtaque.de(
    ".....",
            ".XXX.",
            ".XAX.",
            ".XXX.",
            "....."),
            PadraoAtaque.de(
            ".....",
                    ".XXX.",
                    ".XAX.",
                    ".XXX.",
                    "....."));
    // M2.M5 and M8: same shape, always with A at the center

    public final int[][] leve, pesada;
    ModeloAtaque(int[][] leve, int[][] pesada) { this.leve = leve; this.pesada = pesada; }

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