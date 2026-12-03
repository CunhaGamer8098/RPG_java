package Entidades.NPCs.Inimigos;

import Entidades.NPCs.NPCs;
import Entidades.Entidade;
import Mapas.Direcao;
import Mapas.Mapa;

public abstract class Inimigo extends NPCs {

    protected Autonomia autonomia = new Autonomia();

    public abstract void perseguir(Entidade jogador, Mapa mapa);

    @Override
    public void escolherAcao() {
        // A ação precisa receber o mapa.
    }

    @Override
    public final void escolherAcao(Mapa mapa) {

        if (!estaVivo()) {
            return;
        }

        autonomia.executar(this, mapa);
    }

    @Override
    public void perseguir(Entidade jogador, Mapa mapa) {

        Direcao movimento = mapa.calcularDirecao(this, jogador);

        if (movimento == null) {
            return;
        }

        switch (movimento) {

            case CIMA:
                subir(mapa);
                break;

            case BAIXO:
                descer(mapa);
                break;

            case ESQUERDA:
                esquerda(mapa);
                break;

            case DIREITA:
                direita(mapa);
                break;
        }
    }
}