import Entidades.Entidade;
import Entidades.NPCs.Inimigos.Inimigo;
import Entidades.Player.Classes.Player;
import Mapas.Mapa;

import java.util.ArrayList;
import java.util.Scanner;

public class Turnos {

    Scanner scanner = new Scanner(System.in);

    private final Mapa mapa;

    public Turnos(Mapa mapa) {
        this.mapa = mapa;
    }

    public void jogar() {

        Player jogador = mapa.getPlayer();

        if (jogador == null) {
            System.out.println("Não existe jogador no mapa.");
            return;
        }

        while (jogador.estaVivo() && existemInimigosVivos()) {

            // 1. Turno do jogador
            System.out.println("\n===== TURNO DO JOGADOR =====");

            jogador.escolherAcao(mapa);

            mapa.posicionarCriaturas();

            if (!jogador.estaVivo()) {
                break;
            }

            // 2. Turno dos inimigos
            System.out.println("\n===== TURNO DOS INIMIGOS =====");

            // Cópia para evitar problemas caso a lista original seja modificada.
            ArrayList<Entidade> criaturas =
                    new ArrayList<>(mapa.lista_criaturas_no_mapa);

            for (Entidade entidade : criaturas) {

                if (entidade instanceof Inimigo inimigo
                        && inimigo.estaVivo()) {

                    inimigo.escolherAcao(mapa);

                    mapa.posicionarCriaturas();

                    if (!jogador.estaVivo()) {
                        break;
                    }
                }
            }
        }

        if (jogador.estaVivo()) {
            System.out.println("\n===== VITÓRIA =====");
            System.out.println("Todos os inimigos foram derrotados.");
        }
        else {
            System.out.println("\n===== DERROTA =====");
            System.out.println("O jogador foi derrotado.");
        }
        String entrada = scanner.nextLine();
    }

    private boolean existemInimigosVivos() {

        for (Entidade entidade : mapa.lista_criaturas_no_mapa) {

            if (entidade instanceof Inimigo && entidade.estaVivo()) {
                return true;
            }
        }

        return false;
    }
}