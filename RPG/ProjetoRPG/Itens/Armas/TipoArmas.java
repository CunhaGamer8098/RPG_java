package Itens.Armas;

// modelo 1 : ataque básico distância de uma casa, ou duas para ataque pesado
// modelo 2 : ataque básico distância de uma casa, 3 para ataque pesado
// modelo 3 : ataque com duas casas de distância numa reta, quadrado + 1 para atque pesado
// modelo 4 : quadrado para ataque leve, área com um de distância para ataque pesado
// modelo 5 : quina para ataque leve, quadrado mais um para ataque pesado
// modelo 6 : um de distância para ataque leve, cruz para ataque pesado
// modelo 7 : um de distância para ambos ataques
// modelo 8 : capacete de defesa para ataque leve, raio de defesa para ataque pesado ( defesa absoluta)


//Revisar os ataques e modelos para fazer mais lógica
// Padronizar range nos tipos de armas

import Entidades.Entidade;

public enum TipoArmas {
    ESPADAS(1),
    MACHADOS(1),
    MARTELOS(1),
    KATANAS(2),
    LANCAS(3),
    ALABARDAS(4),
    FOICES(5),
    PUNHOS(6),
    CAJADOS(7),
    SELOS(0),
    ESCUDOS(8);

    // COLOCAR NÍVEL DE ARMAS, MODELO DE ATAQUE E DURABILIDADE
    //int nivel;
    public int modelo_ataque;


    TipoArmas(int modelo_ataque){
        this.modelo_ataque = modelo_ataque;

    }

    public int getModelo_ataque() {
        return modelo_ataque;
    }
    int[][] matriz_1_leve = {
            { 0, 1, 0},
            { 0, 2, 0},
            { 0, 0, 0}
    };

    int[][] matriz_1_pesada = {
            { 0, 1, 1},
            { 0, 2, 0},
            { 0, 0, 0}
    };

    int[][] matriz_2_leve = {
            { 0, 0, 1},
            { 0, 2, 0},
            { 0, 0, 0}
    };

    int[][] matriz_2_pesada = {
            { 1, 1, 1},
            { 0, 2, 0},
            { 0, 0, 0}
    };

    int[][] matriz_3_leve = {
            { 0, 1, 0},
            { 0, 1, 0},
            { 0, 2, 0}
    };

    int[][] matriz_3_pesada = {
            { 1, 1, 1},
            { 1, 1, 0},
            { 2, 0, 0}
    };

    int[][] matriz_4_leve = {
            { 0, 1, 1},
            { 0, 1, 1},
            { 0, 2, 0}
    };

    int[][] matriz_4_pesada = {
            { 1, 1, 1},
            { 1, 2, 1},
            { 1, 1, 1}
    };

    int[][] matriz_5_leve = {
            { 0, 1, 1},
            { 0, 1, 0},
            { 0, 2, 0}
    };

    int[][] matriz_5_pesada = {
            { 1, 1, 1},
            { 0, 1, 1},
            { 0, 2, 0}
    };

    int[][] matriz_6_leve = {
            { 0, 1, 0},
            { 0, 2, 0},
            { 0, 0, 0}
    };

    int[][] matriz_6_pesada = {
            { 0, 1, 0},
            { 1, 2, 1},
            { 0, 1, 0}
    };

    int[][] matriz_7_leve = {
            { 0, 1, 0},
            { 0, 2, 0},
            { 0, 0, 0}
    };

    int[][] matriz_7_pesada = {
            { 0, 1, 0},
            { 0, 2, 0},
            { 0, 0, 0}
    };

    int[][] matriz_8_leve = {
            { 1, 1, 1},
            { 1, 2, 1},
            { 0, 0, 0}
    };

    int[][] matriz_8_pesada = {
            { 1, 1, 1},
            { 1, 2, 1},
            { 1, 1, 1}
    };
}
