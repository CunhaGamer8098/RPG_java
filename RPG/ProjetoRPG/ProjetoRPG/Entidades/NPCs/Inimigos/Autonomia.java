package Entidades.NPCs.Inimigos;

import Entidades.NPCs.NPCs;
import Entidades.Player.Classes.Player;
import Mapas.Direcao;
import Mapas.Mapa;
import Entidades.Entidade;
import java.util.Random;

public abstract class Autonomia extends Inimigo{
    Random random = new Random();

    public void escolherAcao(Inimigo inimigo, Mapa mapa){
        Player jogador = mapa.getPlayer();
        if (jogador == null){
            return;
        }
        int distancia = calcularDistancia(
            inimigo.getPosicao(),
            jogador.getPosicao()
        );
        if ( distancia<=2) {
            int ataque = random.nextInt(2);
            switch(ataque){
                case 0:
                    inimigo.ataqueDireitaLeve(inimigo, mapa, mapa.calcularDirecao(jogador, inimigo));
                    break;
                case 1:
                    inimigo.ataqueDireitaPesado(inimigo, mapa, mapa.calcularDirecao(jogador, inimigo));
                    break;
            }
        }
        else {
            inimigo.perseguir(jogador, mapa);
        }
    }
    public int calcularDistancia(int[] atacante, int[] vitima){
         // Em funcão do eixo X
        int distanciaX = atacante[0] - vitima[0];
        // Em função do eixo Y
        int distanciaY = atacante[1] - vitima[1];
        int distanciaMedia = (distanciaX+distanciaY)/2;
        return distanciaMedia;
    }
}