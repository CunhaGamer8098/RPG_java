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
    Equipados equipado;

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
    public int gasto(Arma arma){
        int gasto_total = arma.destreza + arma.forca + arma.defesa;
        return gasto_total;
    }
    public void atacarArmaDireitaLeve(Mapa mapa, Direcao dir){
        int[][] matriz = this.equipado.armaDir.ataque_leve();
        mapa.posicionarAtaque(this, matriz, dir);
        this.stamina_atual = this.stamina_atual - gasto(this.equipado.armaDir);
    }
    public void atacarArmaDireitaPesado(Mapa mapa, Direcao dir){
        int[][] matriz = this.equipado.armaDir.ataque_pesado();
        mapa.posicionarAtaque(this, matriz, dir);
        this.stamina_atual = this.stamina_atual - 2*gasto(this.equipado.armaDir);
    }
    public void atacarArmaEsquerdaLeve(Mapa mapa, Direcao dir){
        int[][] matriz = this.equipado.armaEsq.ataque_leve();
        mapa.posicionarAtaque(this, matriz, dir);
        this.stamina_atual = this.stamina_atual - gasto(this.equipado.armaEsq);
    }
    public void atacarArmaEsquerdaPesado(Mapa mapa, Direcao dir){
        int[][] matriz = this.equipado.armaDir.ataque_pesado();
        mapa.posicionarAtaque(this, matriz, dir);
        this.stamina_atual = this.stamina_atual - 2*gasto(this.equipado.armaEsq);
    }
    public void receberDanoFisico(Arma arma_usada, Entidade atacante){
        int dano_real = arma_usada.dano*atacante.
        int media_defesa_armadura = (this.equipado.capacete_atual.def_fis + 
        this.equipado.peitoral_atual.def_fis + 
        this.equipado.luvas_atual.def_fis + 
        this.equipado.calcas_atual.def_fis + 
        this.equipado.botas_atual.def_fis +)/5;

        int defesa_real = media_defesa_armadura + 
        this.equipado.arma_atual_dir.defesa + 
        this.equipado.arma_atual_esq.defesa; 
        
    }
    public void receberDanoMagico(Magia magia_usada, Entidade atacante){
        int dano_real = magia_usada.dano + atacante.
        int media_defesa_armadura = (this.equipado.capacete_atual.def_mag + 
        this.equipado.peitoral_atual.def_mag + 
        this.equipado.luvas_atual.def_mag + 
        this.equipado.calcas_atual.def_mag + 
        this.equipado.botas_atual.def_mag +)/5;

        int defesa_real = media_defesa_armadura + 
        this.equipado.arma_atual_dir.defesa + 
        this.equipado.arma_atual_esq.defesa; 
        
    }
}
