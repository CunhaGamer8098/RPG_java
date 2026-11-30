package Entidades;

import Entidades.Player.Classes.Classes;
import Entidades.Player.Estado;
import Itens.Armas.Armas;
import Itens.Armas.ArmasListas;
import Itens.Equipados;
import Itens.Equipamentos.Equipamentos;
import Itens.Equipamentos.ListasEquipamentos;
import Mapas.Direcao;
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
    Armas armaDir, armaEsq;
    Equipamentos capacete, peitoral, luvas, calcas, botas;

    public abstract int getCodigoMapa();

    public int[] getPosicao(){
        return this.posicao;
    }
    public void setPosicao(int linha, int coluna) {
        this.posicao = new int[]{linha, coluna};
    }
    public void subir(Mapa mapa) {
        mover(mapa, 0, -1);
    }

    public void descer(Mapa mapa) {
        mover(mapa, 0, 1);
    }

    public void direita(Mapa mapa) {
        mover(mapa, 1, 0);
    }

    public void esquerda(Mapa mapa) {
        mover(mapa, -1, 0);
    }
    private void mover(Mapa mapa, int deltaLinha, int deltaColuna) {

        int linha = this.posicao[0] + deltaLinha;
        int coluna = this.posicao[1] + deltaColuna;

        if (mapa.posicaoValida(linha, coluna)) {
            setPosicao(linha, coluna);
        }
    }
    public void atacarArmaDireitaLeve(Mapa mapa, Direcao dir){
        int[][] matriz = this.armaDir.ataque_leve();
        mapa.posicionarAtaque(this, matriz, dir);
    }
    public void atacarArmaDireitaPesado(Mapa mapa, Direcao dir){
        int[][] matriz = this.armaDir.ataque_pesado();
        mapa.posicionarAtaque(this, matriz, dir);
    }
    public void atacarArmaEsquerdaLeve(Mapa mapa, Direcao dir){
        int[][] matriz = this.armaEsq.ataque_leve();
        mapa.posicionarAtaque(this, matriz, dir);
    }
    public void atacarArmaEsquerdaPesado(Mapa mapa, Direcao dir){
        int[][] matriz = this.armaDir.ataque_pesado();
        mapa.posicionarAtaque(this, matriz, dir);
    }
}
