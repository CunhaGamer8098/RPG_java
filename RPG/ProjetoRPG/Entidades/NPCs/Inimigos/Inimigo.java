package Entidades.NPCs.Inimigos;

import Entidades.NPCs.NPCs;
import Mapas.Direcao;
import Mapas.Mapa;
import Entidades.Entidade;

public abstract class Inimigo extends NPCs {

    public abstract void perseguir(Entidade jogador, Mapa mapa);

    public void ataqueDireitaLeve(Entidade entidade, Mapa mapa, Direcao direcao){
        entidade.atacarArmaDireitaLeve(mapa, direcao);
    }
    public void ataqueDireitaPesado(Entidade entidade, Mapa mapa, Direcao direcao){
        entidade.atacarArmaDireitaPesado(mapa, direcao);
    }
}