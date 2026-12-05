package Itens;
import Itens.Armas.Armas;
import Itens.Armas.ArmasListas;
import Itens.Equipamentos.Equipamentos;
import Itens.Equipamentos.ListasEquipamentos;
import Itens.Magias.Magias;

import java.util.ArrayList;

public class Equipados {
    //Variável de durabilidade,
    //protected int durabilidade;
    //armas e armaduras equipados
    public Armas arma_atual_dir;
    public Armas arma_atual_esq;
    public Equipamentos capacete_atual;
    public Equipamentos peitoral_atual;
    public Equipamentos luvas_atual;
    public Equipamentos calcas_atual;
    public Equipamentos botas_atual;
    
    protected ArrayList<Equipamentos> InventoryArmaduras;
    protected ArrayList<Armas> InventoryArmas;
    protected ArrayList<Magias> MagiasConhecidas;

    protected int[] posicao;



    public Equipados(Armas arma_atual_dir, Armas arma_atual_esq, Equipamentos capacete_atual, Equipamentos peitoral_atual, Equipamentos luvas_atual, Equipamentos calcas_atual, Equipamentos botas_atual){
        this.arma_atual_dir = arma_atual_dir;
        this.arma_atual_esq = arma_atual_esq;
        this.capacete_atual = capacete_atual;
        this.peitoral_atual = peitoral_atual;
        this.luvas_atual = luvas_atual;
        this.calcas_atual = calcas_atual;
        this.botas_atual = botas_atual;


    }
    // Assim, de forma semelhate a DS posso colocar e desmontar sets para depois posicioná-los no chão
    public int getCodigoMapa() {
        return 5;
    }
}