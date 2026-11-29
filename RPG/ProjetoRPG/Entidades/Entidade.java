package Entidades;

import Entidades.Player.Classes.Classes;
import Entidades.Player.Estado;
import Itens.Equipados;
import Mapas.Mapa;

public abstract class Entidade {

    public String nome;
    protected Estado estado_atual;
    public int nivel;
    public int[] posicao;
    protected int vida_max;
    protected int vida_atual;
    protected int stamina_max;
    protected int stamina_atual;
    protected int mana_max;
    protected int mana_atual;

    public abstract int getCodigoMapa();

    public int[] getPosicao(){
        return this.posicao;
    }
    public void setPosicao(int linha, int coluna) {
        this.posicao = new int[]{linha, coluna};
    }
    public void subir(Mapa mapa) {
        mover(mapa, -1, 0);
    }

    public void descer(Mapa mapa) {
        mover(mapa, 1, 0);
    }

    public void direita(Mapa mapa) {
        mover(mapa, 0, 1);
    }

    public void esquerda(Mapa mapa) {
        mover(mapa, 0, -1);
    }
    private void mover(Mapa mapa, int deltaLinha, int deltaColuna) {

        int linha = this.posicao[0] + deltaLinha;
        int coluna = this.posicao[1] + deltaColuna;

        if (mapa.posicaoValida(linha, coluna)) {
            setPosicao(linha, coluna);
        }
    }
}
