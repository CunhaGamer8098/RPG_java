package Entidades.NPCs.Inimigos.Dummys;

import Entidades.Entidade;
import Entidades.NPCs.Inimigos.Inimigo;
import Entidades.NPCs.NPCs;
import Entidades.Player.Classes.Player;
import Entidades.Player.Estado;
import Itens.KitsPredefinidos;
import Mapas.Direcao;
import Mapas.Mapa;

import java.util.ArrayList;

public class InimigosDummys extends Inimigo {

    ArrayList<Player> players = new ArrayList<>();

    int dano_fisico, dano_magico, defesa_fisica, defesa_magica, exp_drop;
    float drop_rate;
    KitsPredefinidos kit;
    public InimigosDummys(Lista_Inimigos inimigo, Mapa mapa){
        this.nome = inimigo.nome;
        this.estado_atual = Estado.VIVO;

        this.vida_max = inimigo.vida;
        this.vida_atual = inimigo.vida;

        this.dano_fisico = inimigo.dano_fisico;
        this.dano_magico = inimigo.dano_magico;
        this.defesa_fisica = inimigo.defesa_fisica;
        this.defesa_magica = inimigo.defesa_magica;
        this.exp_drop = inimigo.exp_drop;
        this.drop_rate = inimigo.drop_rate;
        this.kit = inimigo.kit;

        this.equipados = this.kit == null
                ? null
                : this.kit.criar();

        this.stamina_max = 100;
        this.stamina_atual = this.stamina_max;
        this.nivel = this.calcularMediaNivel();
        this.posicao = mapa.sortearPosicaoValida();

        this.stamina_max = 100;
        this.stamina_atual = this.stamina_max;
        this.atualizarStatusNivel();

    }
    public void atualizarStatusNivel(){
        this.vida_max = this.vida_max * this.nivel;
        this.vida_atual = this.vida_atual * this.nivel;

        this.dano_fisico = this.dano_fisico * this.nivel;
        this.dano_magico = this.dano_magico * this.nivel;
        this.defesa_fisica = this.defesa_fisica * this.nivel;
        this.defesa_magica = this.defesa_magica * this.nivel;
    }
    public int calcularMediaNivel() {

        if (players.isEmpty()) {
            return 1;
        }

        int soma = 0;

        for (Player p : players) {
            soma += p.nivel;
        }

        return soma / players.size();
    }
    @Override
    public int getCodigoMapa() {
        return 4;
    }

    @Override
    public int getMultiplicadorFisico() { return this.dano_fisico; }

    @Override
    public int getMultiplicadorMagico() { return this.dano_magico; }


    public void perseguir(Entidade jogador, Mapa mapa){
        Direcao movimento = mapa.calcularDirecao(jogador, this);
        switch (movimento){
            case Direcao.CIMA:
                this.subir(mapa);
                break;
            case Direcao.BAIXO:
                this.descer(mapa);
                break;
            case Direcao.ESQUERDA:
                this.esquerda(mapa);
                break;
            case Direcao.DIREITA:
                this.direita(mapa);
                break;
        }
    }

    public void ataqueDireitaLeve(Entidade entidade, Mapa mapa, Direcao direcao){
        entidade.atacarArmaDireitaLeve(mapa, direcao);
    }
    public void ataqueDireitaPesado(Entidade entidade, Mapa mapa, Direcao direcao){
        entidade.atacarArmaDireitaPesado(mapa, direcao);
    }

}

