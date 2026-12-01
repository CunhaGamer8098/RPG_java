import Entidades.Entidade;
import Entidades.NPCs.Inimigos.Dummys.InimigosDummys;
import Entidades.NPCs.Inimigos.Dummys.Lista_Inimigos;
import Entidades.Player.Classes.Player;

import Entidades.Player.Classes.Classes;
import Mapas.Direcao;
import Mapas.Mapa;
import Mapas.TiposDeMapa;

import java.sql.SQLOutput;


public class Main {
    public static void main(String[] args){

        Player kenan = new Player("kenan", new int[]{10, 10}, Classes.BANDIDO);
        kenan.printarDados();
        Mapa cenario1 = new Mapa(TiposDeMapa.JARDIM_REAL);
        InimigosDummys inimigo1 = new InimigosDummys(Lista_Inimigos.NOX_NIGHTMAIDEN,cenario1);
        InimigosDummys inimigo2 = new InimigosDummys(Lista_Inimigos.ALBINAURIC,cenario1);
        InimigosDummys inimigo3 = new InimigosDummys(Lista_Inimigos.BEAST_SKELETON,cenario1);
        InimigosDummys inimigo4 = new InimigosDummys(Lista_Inimigos.CRAB,cenario1);
        InimigosDummys inimigo5 = new InimigosDummys(Lista_Inimigos.CURSEBLADE,cenario1);

        cenario1.posicionar(kenan);
        cenario1.posicionar(inimigo1);
        cenario1.posicionar(inimigo2);
        cenario1.posicionar(inimigo3);
        cenario1.posicionar(inimigo4);
        cenario1.posicionar(inimigo5);

        kenan.direita(cenario1);
        cenario1.posicionarCriaturas();

        Turnos jogo = new Turnos(cenario1);
        //kenan.atacarArmaDireitaLeve(cenario1, Direcao.BAIXO);
    }

}
