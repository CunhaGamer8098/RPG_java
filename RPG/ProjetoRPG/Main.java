import Entidades.Player.Classes.Player;

import Entidades.Player.Classes.Classes;
import Mapas.Mapa;
import Mapas.TiposDeMapa;


public class Main {
    public static void main(String[] args){

        Player kenan = new Player("kenan", new int[]{10, 10}, Classes.BANDIDO);
        kenan.printarDados();

        Mapa cenario1 = new Mapa(TiposDeMapa.ARENA_DOS_CAMPEOES);
        cenario1.posicionarEntidade(kenan, cenario1.getMapa_atual());
        kenan.direita(cenario1);
        cenario1.posicionarEntidade(kenan, cenario1.getMapa_atual());

        // A fazer
        /*Etapa	Objetivo
        1  	Corrigir Entidade e heranças
        2	Corrigir Mapa e posicionamento
        3	Implementar sorteio de posições
        4	Conectar armas aos modelos
        5	Finalizar ataques nas quatro direções
        6	Implementar dano e morte
        */
    }

}
