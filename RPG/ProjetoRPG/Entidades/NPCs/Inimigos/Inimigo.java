package Entidades.NPCs.Inimigos;

import Entidades.NPCs.NPCs;
import Mapas.Direcao;
import Mapas.Mapa;
import Entidades.Entidade;

public abstract class Inimigo extends NPCs {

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