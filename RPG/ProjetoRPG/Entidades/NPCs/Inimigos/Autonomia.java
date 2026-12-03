package Entidades.NPCs.Inimigos;

import Entidades.Player.Classes.Player;
import Mapas.Direcao;
import Mapas.Mapa;

import java.util.Random;

public class Autonomia {

    private final Random random = new Random();

    public void executar(Inimigo inimigo, Mapa mapa) {

        Player jogador = mapa.getPlayer();

        if (jogador == null || !jogador.estaVivo() || !inimigo.estaVivo()) {
            return;
        }

        int diferencaLinha =
                jogador.getPosicao()[0] - inimigo.getPosicao()[0];

        int diferencaColuna =
                jogador.getPosicao()[1] - inimigo.getPosicao()[1];

        int distancia = calcularDistancia(
                inimigo.getPosicao(),
                jogador.getPosicao()
        );

        Direcao direcao = mapa.calcularDirecao(inimigo, jogador);

        // Por enquanto, o inimigo só ataca quando está alinhado
        // horizontal ou verticalmente com o jogador.
        boolean alinhado = diferencaLinha == 0 || diferencaColuna == 0;

        if (distancia > 0 && distancia <= 2 && alinhado) {

            // Animais e monstros sem armas utilizam ataque natural.
            if (!inimigo.temArmaDireita()) {
                inimigo.atacarDesarmado(mapa, direcao);
                return;
            }

            // 25% de chance de tentar um ataque pesado.
            boolean tentarPesado = random.nextInt(4) == 0;

            if (tentarPesado &&
                    inimigo.temStaminaParaAtaqueDireita(true)) {

                inimigo.atacarArmaDireitaPesado(mapa, direcao);

            }
            else if (inimigo.temStaminaParaAtaqueDireita(false)) {

                inimigo.atacarArmaDireitaLeve(mapa, direcao);

            }
            else {

                inimigo.recuperarStamina(10);
            }

        }
        else {

            inimigo.perseguir(jogador, mapa);
        }
    }

    public int calcularDistancia(int[] atacante, int[] vitima) {

        int distanciaLinha = Math.abs(atacante[0] - vitima[0]);
        int distanciaColuna = Math.abs(atacante[1] - vitima[1]);

        return distanciaLinha + distanciaColuna;
    }
}