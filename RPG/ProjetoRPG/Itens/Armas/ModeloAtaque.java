package Itens.Armas;

import Itens.Armas.PadraoAtaque;

public enum ModeloAtaque {
    M1(PadraoAtaque.de(".....", "..X..", "..A..", ".....", "....."),
            PadraoAtaque.de(".....", "..XX.", "..A..", ".....", ".....")),
    M6(PadraoAtaque.de(".....", "..X..", "..A..", ".....", "....."),
            PadraoAtaque.de(".....", "..X..", ".XAX.", "..X..", ".....")),
    M7(PadraoAtaque.de(".....", "..X..", "..A..", ".....", "....."),
            PadraoAtaque.de(".....", "..X..", "..A..", ".....", "....."));
    // M2..M5 and M8: same shape, always with A at the center

    public final int[][] leve, pesada;
    ModeloAtaque(int[][] leve, int[][] pesada) { this.leve = leve; this.pesada = pesada; }
}