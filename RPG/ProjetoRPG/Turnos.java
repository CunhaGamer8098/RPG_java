import Entidades.Entidade;
import Mapas.Mapa;

import java.util.ArrayList;

public class Turnos {
    ArrayList<Entidade> lista_criaturas;
    Mapa mapa;
    int mapas_vencidos;

    public Turnos(Mapa mapa){
        this.lista_criaturas = (ArrayList<Entidade>) mapa.lista_criaturas_no_mapa;
        this.mapa = mapa;
        this.mapas_vencidos = 0;
    }
    public void jogar(){
        while (this.mapas_vencidos <=20){
            for (Entidade e: this.lista_criaturas){
                e.escolherAcao(this.mapa);
                System.out.println("Turno Completo");
            }
            mapa.desenhar_mapa();
        }
    }
}
