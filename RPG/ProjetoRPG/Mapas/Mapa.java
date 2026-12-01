
package Mapas;

import Entidades.Entidade;
import Entidades.Player.Classes.Player;
import Itens.Armas.PadraoAtaque;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Mapa {

    // 0 = espaço livre
    // 1 = parede
    // 2 = jogador
    // 3 = NPC amigo
    // 4 = NPC inimigo
    // 5 = item
    // 6 = porta
    // 7 = área de ataque

    public List<Entidade> lista_criaturas_no_mapa;

    private int[][] mapa_antigo;
    private int[][] mapa_atual;
    private int[][] mapa_ataque;

    private final Random random = new Random();

    public Mapa(TiposDeMapa mapa) {

        this.lista_criaturas_no_mapa = new ArrayList<>();

        this.mapa_antigo = copiarMatriz(mapa.matriz);

        int linhas = mapa_antigo.length;
        int colunas = mapa_antigo[0].length;

        this.mapa_atual = new int[linhas][colunas];
        this.mapa_ataque = new int[linhas][colunas];

        resetarMapa();
    }

    private int[][] copiarMatriz(int[][] original) {

        int[][] copia = new int[original.length][];

        for (int i = 0; i < original.length; i++) {
            copia[i] = original[i].clone();
        }

        return copia;
    }

    public int[][] getMapa_atual() {
        return mapa_atual;
    }

    // =====================================================
    // DESENHO
    // =====================================================

    public void desenhar_mapa() {

        for (int i = 0; i < mapa_atual.length; i++) {

            for (int j = 0; j < mapa_atual[i].length; j++) {

                if (mapa_ataque[i][j] == 7) {
                    System.out.print("/xx/");
                    continue;
                }

                switch (mapa_atual[i][j]) {

                    case 0:
                        System.out.print("____");
                        break;

                    case 2:
                        System.out.print("-P1-");
                        break;

                    case 3:
                        System.out.print("-AM-");
                        break;

                    case 4:
                        System.out.print("-IN-");
                        break;

                    case 5:
                        System.out.print("-IT-");
                        break;

                    case 6:
                        System.out.print("[bd]");
                        break;

                    default:
                        System.out.print("||||");
                        break;
                }
            }

            System.out.println();
        }
    }

    // =====================================================
    // RESETAR MAPA
    // =====================================================

    public void resetarMapa() {

        for (int i = 0; i < mapa_antigo.length; i++) {
            mapa_atual[i] = mapa_antigo[i].clone();
        }
    }

    // =====================================================
    // POSICIONAMENTO DE ENTIDADES
    // =====================================================

    public void posicionar(Entidade entidade) {

        if (!lista_criaturas_no_mapa.contains(entidade)) {
            lista_criaturas_no_mapa.add(entidade);
        }

        int[] p = entidade.getPosicao();

        if (!posicaoValida(p[0], p[1], entidade)) {

            int[] nova = sortearPosicaoValida();

            if (nova == null) {
                lista_criaturas_no_mapa.remove(entidade);
                throw new IllegalStateException(
                    "Não existem posições livres no mapa."
                );
            }

            entidade.setPosicao(nova[0], nova[1]);
        }

        posicionarCriaturas();
    }

    private void colocarNoMapa(Entidade entidade) {

        int[] p = entidade.getPosicao();

        if (dentro(p[0], p[1])) {
            mapa_atual[p[0]][p[1]] = entidade.getCodigoMapa();
        }
    }

    public void posicionarCriaturas() {

        resetarMapa();

        for (Entidade entidade : lista_criaturas_no_mapa) {
            colocarNoMapa(entidade);
        }

        desenhar_mapa();
    }

    // =====================================================
    // VALIDAÇÃO DE POSIÇÃO
    // =====================================================

    public boolean posicaoValida(
        int linha,
        int coluna,
        Entidade ignorar
    ) {

        if (!dentro(linha, coluna)) {
            return false;
        }

        // Verifica paredes
        if (mapa_antigo[linha][coluna] == 1) {
            return false;
        }

        // Verifica outras entidades
        for (Entidade entidade : lista_criaturas_no_mapa) {

            if (entidade == ignorar) {
                continue;
            }

            int[] p = entidade.getPosicao();

            if (p[0] == linha && p[1] == coluna) {
                return false;
            }
        }

        return true;
    }

    public boolean posicaoValida(int linha, int coluna) {
        return posicaoValida(linha, coluna, null);
    }

    private boolean dentro(int linha, int coluna) {

        return linha >= 0
            && coluna >= 0
            && linha < mapa_atual.length
            && coluna < mapa_atual[0].length;
    }

    // =====================================================
    // POSIÇÃO ALEATÓRIA
    // =====================================================

    public int[] sortearPosicaoValida() {

        List<int[]> posicoesLivres = new ArrayList<>();

        for (int i = 0; i < mapa_atual.length; i++) {

            for (int j = 0; j < mapa_atual[i].length; j++) {

                if (posicaoValida(i, j)) {
                    posicoesLivres.add(new int[]{i, j});
                }
            }
        }

        if (posicoesLivres.isEmpty()) {
            return null;
        }

        return posicoesLivres.get(
            random.nextInt(posicoesLivres.size())
        );
    }

    // =====================================================
    // SISTEMA DE ATAQUE
    // =====================================================

    public void posicionarAtaque(
        Entidade atacante,
        int[][] padrao,
        Direcao dir
    ) {

        mapa_ataque = new int[mapa_atual.length]
                              [mapa_atual[0].length];

        int[][] padraoGirado =
            PadraoAtaque.girar(padrao, dir.ordinal());

        int centroLinha = padraoGirado.length / 2;
        int centroColuna = padraoGirado[0].length / 2;

        int[] pos = atacante.getPosicao();

        for (int i = 0; i < padraoGirado.length; i++) {

            for (int j = 0; j < padraoGirado[i].length; j++) {

                if (padraoGirado[i][j] != 1) {
                    continue;
                }

                int linha = pos[0] + (i - centroLinha);
                int coluna = pos[1] + (j - centroColuna);

                if (dentro(linha, coluna)
                    && mapa_antigo[linha][coluna] != 1) {

                    mapa_ataque[linha][coluna] = 7;
                }
            }
        }
    }

    public List<Entidade> alvosAtingidos(Entidade atacante) {

        List<Entidade> alvos = new ArrayList<>();

        for (Entidade entidade : lista_criaturas_no_mapa) {

            if (entidade == atacante) {
                continue;
            }

            int[] p = entidade.getPosicao();

            if (dentro(p[0], p[1])
                && mapa_ataque[p[0]][p[1]] == 7) {

                alvos.add(entidade);
            }
        }

        return alvos;
    }

    public void limparAtaque() {

        mapa_ataque = new int[mapa_atual.length]
                              [mapa_atual[0].length];
    }

    // =====================================================
    // DIREÇÃO
    // =====================================================

    public Direcao calcularDirecao(
        Entidade vitima,
        Entidade atacante
    ) {

        int distanciaX =
            atacante.getPosicao()[0] - vitima.getPosicao()[0];

        int distanciaY =
            atacante.getPosicao()[1] - vitima.getPosicao()[1];

        if (distanciaX > 0 && distanciaY == 0) {
            return Direcao.CIMA;
        }

        if (distanciaX < 0 && distanciaY == 0) {
            return Direcao.BAIXO;
        }

        if (distanciaX == 0 && distanciaY > 0) {
            return Direcao.ESQUERDA;
        }

        if (distanciaX == 0 && distanciaY < 0) {
            return Direcao.DIREITA;
        }

        return null;
    }

    // =====================================================
    // JOGADOR
    // =====================================================

    public Player getPlayer() {

        for (Entidade entidade : lista_criaturas_no_mapa) {

            if (entidade instanceof Player jogador) {
                return jogador;
            }
        }

        return null;
    }
}
