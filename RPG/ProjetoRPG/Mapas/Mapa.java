package Mapas;
    // ID COISA
    // 0 Casa vazia que pode ser ocupada.
    // 1 Blocos que não podem ser ultrapassados
    // 2 Entidades.Player
    // 3 NPC amigo
    // 4 NPC inimigo
    // 5 Item -- Isso significa enumerar os itens por códigos de Dois dígitos
    // 6 Portas para outros mapas
    // 7 Casas que estão sofrendo ataque de armas

import Entidades.Entidade;
import Entidades.Player.Classes.Player;
import Entidades.Player.Personagem;
import Itens.Armas.PadraoAtaque;
import Entidades.Player.Classes.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Mapa {
    // Mapas serão criados a partir de uma matriz a qual é definida por zeros e
    // Variável que categoriza o que está na posição do mapa, sendo esse alterado pelo turno
    public List<Entidade> lista_criaturas_no_mapa;
    int[][] mapa_antigo;
    int[][] mapa_atual;
    int[][] mapa_ataque;

    Random random = new Random();

    public Mapa(TiposDeMapa mapa) {

        this.lista_criaturas_no_mapa = new ArrayList<>();

        this.mapa_antigo = mapa.matriz;
        this.mapa_atual = new int[20][20];
        this.mapa_ataque = new int[20][20];

        resetarMapa();
    }

    public int[][] getMapa_atual() {
        return mapa_atual;
    }

    public void desenhar_mapa() {
        desenhar(false);
    }

    public void desenhar_mapa_ataque() {
        desenhar(true);
    }

    private void desenhar(boolean mostrarAtaque) {

        for (int i = 0; i < mapa_atual.length; i++) {

            for (int j = 0; j < mapa_atual[i].length; j++) {

                int celula = mapa_atual[i][j];

                if (mostrarAtaque && mapa_ataque[i][j] == 7) {

                    // Mantém a identificação da entidade atingida
                    if (celula == 2) {
                        System.out.print("P1XX");
                    }
                    else if (celula == 4) {
                        System.out.print("INXX");
                    }
                    else {
                        System.out.print("/xx/");
                    }

                    continue;
                }

                switch (celula) {

                    case 0:
                        System.out.print("____");
                        break;

                    case 1:
                        System.out.print("||||");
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
    //Transformar a partir do for na lista de criaturas do mapa
    public void posicionarEntidade(Entidade pessoa, int[][] mapa_base) {

        int y = pessoa.posicao[0];
        int x = pessoa.posicao[1];

        this.resetarMapa();

        while (mapa_base[y][x] == 1){

            // tenta valores brancos da esquerda e direita
            if (pessoa.posicao[0]+1<20){
                pessoa.posicao[0] = pessoa.posicao[0] + 1;
                y = pessoa.posicao[0];
            }
            else {
                pessoa.posicao[0] = pessoa.posicao[0] - 1;
                y = pessoa.posicao[0];
            }

            // tenta valores brancos de cima e baixo
            if (pessoa.posicao[1]+1<20){
                pessoa.posicao[1] = pessoa.posicao[1] + 1;
                x = pessoa.posicao[1];
            }
            else {
                pessoa.posicao[1] = pessoa.posicao[1] - 1;
                x = pessoa.posicao[0];
            }
        }
        if (this.mapa_atual[x][y] == 0) {
            this.mapa_atual[x][y] = pessoa.getCodigoMapa();
        }
        this.desenhar_mapa();

    }
    public void resetarMapa(){
        for (int i = 0; this.mapa_antigo.length > i; i++){
            this.mapa_atual[i] = this.mapa_antigo[i].clone();

        }
    }
    public void posicionar(Entidade entidade) {
        // 1) sempre entra na lista
        if (!lista_criaturas_no_mapa.contains(entidade)) {
            lista_criaturas_no_mapa.add(entidade);
        }

        // 2) se a posição for inválida, procura outra
        int[] p = entidade.getPosicao();
        if (!posicaoValida(p[0], p[1], entidade)) {
            System.out.println("Posição inválida " + p[0] + "," + p[1] + " para a entidade, sorteando outra.");
            int[] nova;
            do {
                nova = sortearPosicaoValida();
            } while (!posicaoValida(nova[0], nova[1], entidade));
            entidade.setPosicao(nova[0], nova[1]);
        }

        // 3) redesenha todas as entidades, não só esta
        posicionarCriaturas();
    }

    // Coloca a entidade sem resetar o mapa
    private void colocarNoMapa(Entidade entidade) {

        if (!entidade.estaVivo()) {
            return;
        }

        int[] p = entidade.getPosicao();

        mapa_atual[p[0]][p[1]] = entidade.getCodigoMapa();
    }

    public void posicionarCriaturas() {

        resetarMapa();

        for (Entidade entidade : lista_criaturas_no_mapa) {
            colocarNoMapa(entidade);
        }

        desenhar_mapa();
    }

    // Versão que ignora a própria entidade
    public boolean posicaoValida(int linha, int coluna, Entidade ignorar) {
        if (linha < 0 || linha >= mapa_atual.length) return false;
        if (coluna < 0 || coluna >= mapa_atual[linha].length) return false;
        if (mapa_antigo[linha][coluna] == 1) return false;   // parede

        for (Entidade e : lista_criaturas_no_mapa) {
            if (e == ignorar) continue;
            int[] p = e.getPosicao();
            if (p[0] == linha && p[1] == coluna) return false;
        }
        return true;
    }

    // Mantém a assinatura antiga funcionando
    public boolean posicaoValida(int linha, int coluna) {
        return posicaoValida(linha, coluna, null);
    }
    public List<Entidade> posicionarAtaque(
            Entidade atacante,
            int[][] padrao,
            Direcao direcao) {

        mapa_ataque = new int[mapa_atual.length][mapa_atual[0].length];

        if (direcao == null) {
            return new ArrayList<>();
        }

        int[][] padraoGirado = PadraoAtaque.girar(padrao, direcao.ordinal());
        int centro = padraoGirado.length / 2;

        for (int i = 0; i < padraoGirado.length; i++) {
            for (int j = 0; j < padraoGirado[i].length; j++) {

                // 9 representa uma célula X do padrão
                if (padraoGirado[i][j] != 9) {
                    continue;
                }

                int linha = atacante.getPosicao()[0] + (i - centro);
                int coluna = atacante.getPosicao()[1] + (j - centro);

                if (dentro(linha, coluna) && mapa_antigo[linha][coluna] != 1) {
                    mapa_ataque[linha][coluna] = 7;
                }
            }
        }

        List<Entidade> alvos = alvosAtingidos(atacante);

        desenhar_mapa_ataque();

        return alvos;
    }

    private boolean dentro(int l, int c) {
        return l >= 0 && c >= 0 && l < mapa_atual.length && c < mapa_atual[0].length;
    }
    public List<Entidade> alvosAtingidos(Entidade atacante) {

        List<Entidade> alvos = new ArrayList<>();

        for (Entidade entidade : lista_criaturas_no_mapa) {

            if (entidade == atacante
                    || !entidade.estaVivo()
                    || entidade.getCodigoMapa() == atacante.getCodigoMapa()) {
                continue;
            }

            int linha = entidade.getPosicao()[0];
            int coluna = entidade.getPosicao()[1];

            if (!dentro(linha, coluna)) {
                continue;
            }

            if (mapa_ataque[linha][coluna] == 7) {
                alvos.add(entidade);
            }

        }

        return alvos;
    }
    public int[] sortearPosicaoValida(){
        int posicaoX = random.nextInt(20);
        int posicaoY = random.nextInt(20);
        while (this.mapa_antigo[posicaoX][posicaoY] != 0){
            posicaoX = random.nextInt(20);
            posicaoY = random.nextInt(20);
        }
        return new int[]{posicaoX, posicaoY};

    }
    public Direcao calcularDirecao(Entidade origem, Entidade destino) {

        int diferencaLinha =
                destino.getPosicao()[0] - origem.getPosicao()[0];

        int diferencaColuna =
                destino.getPosicao()[1] - origem.getPosicao()[1];

        if (diferencaLinha == 0 && diferencaColuna == 0) {
            return null;
        }

        // Prioriza o eixo com maior distância.
        if (Math.abs(diferencaLinha) >= Math.abs(diferencaColuna)) {

            return diferencaLinha < 0
                    ? Direcao.CIMA
                    : Direcao.BAIXO;
        }

        return diferencaColuna < 0
                ? Direcao.ESQUERDA
                : Direcao.DIREITA;
    }
    public Player getPlayer(){
        for (Entidade entidade: lista_criaturas_no_mapa){
            if (entidade instanceof Player jogador){
                return jogador;
            }
        }
        return null;
    }

}
