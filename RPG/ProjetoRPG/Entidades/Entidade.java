package Entidades;

import Entidades.Player.Estado;
import Itens.KitsPredefinidos;

public abstract class Entidade {

    public String nome;
    protected Estado estado_atual;
    protected int nivel;
    public int[] posicao;
    protected int vida_max;
    protected int vida_atual;
    protected int stamina_max;
    protected int stamina_atual;
    protected int mana_max;
    protected int mana_atual;
    protected KitsPredefinidos kit;

    public Entidade() {
        this.nome = nome;
        this.estado_atual = estado_atual;
        this.nivel = nivel;
        this.posicao = posicao;
        this.vida_max = vida_max;
        this.vida_atual = vida_atual;
        this.stamina_max = stamina_max;
        this.stamina_atual = stamina_atual;
        this.mana_max = mana_max;
        this.mana_atual = mana_atual;
        this.kit = kit;
    }

    public void atacar(){

    }
    public void descer(){
        this.posicao[1] = this.posicao[1] + 1;
    }
    public void subir(){

        this.posicao[1] = this.posicao[1] - 1;
    }
    public void direita(){
        this.posicao[0] = this.posicao[0] - 1;
    }
    public void esquerda(){
        this.posicao[0] = this.posicao[0] + 1;
    }
}
