import Entidades.Entidade;
import Mapas.Mapa;

import java.util.ArrayList;

public class Turnos {
    ArrayList<Entidade> lista_criaturas;
    Mapa mapa;

    public Turnos(Mapa mapa){
        this.lista_criaturas = (ArrayList<Entidade>) mapa.lista_criaturas_no_mapa;
        this.mapa = mapa;
    }
    public void jogar(){
        for (Entidade e: this.lista_criaturas){
            e.escolherAcao(this.mapa);
        }
    }
}
