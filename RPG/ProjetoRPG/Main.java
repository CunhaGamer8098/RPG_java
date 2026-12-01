import Entidades.NPCs.Inimigos.Dummys.InimigosDummys;
import Entidades.NPCs.Inimigos.Dummys.Lista_Inimigos;
import Entidades.Player.Classes.Player;

import Entidades.Player.Classes.Classes;
import Mapas.Direcao;
import Mapas.Mapa;
import Mapas.TiposDeMapa;


public class Main {
    public static void main(String[] args){

        Player kenan = new Player("kenan", new int[]{10, 10}, Classes.BANDIDO);
        kenan.printarDados();
        Mapa cenario1 = new Mapa(TiposDeMapa.JARDIM_REAL);
        InimigosDummys inimigo1 = new InimigosDummys(Lista_Inimigos.NOX_NIGHTMAIDEN,cenario1);
        //InimigosDummys inimigo2 = new InimigosDummys(Lista_Inimigos.ALBINAURIC,cenario1);
        //InimigosDummys inimigo3 = new InimigosDummys(Lista_Inimigos.BEAST_SKELETON,cenario1);
        //InimigosDummys inimigo4 = new InimigosDummys(Lista_Inimigos.CRAB,cenario1);
        //InimigosDummys inimigo5 = new InimigosDummys(Lista_Inimigos.CURSEBLADE,cenario1);
        System.out.println(cenario1.lista_criaturas_no_mapa);


        cenario1.posicionarCriaturas();
        kenan.direita(cenario1);
        cenario1.posicionarCriaturas();
        //kenan.atacarArmaEsquerdaLeve(cenario1, Direcao.BAIXO);
    }

}
