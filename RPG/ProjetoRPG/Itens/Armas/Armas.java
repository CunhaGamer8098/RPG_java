package Itens.Armas;

public class Armas {
    String nome;
    public int  forca;
    public int destreza;
    int inteligencia;
    int fe;
    // Range, de blocos no mapa;
    int alcance;
    //(Dano, defesa)Estipulados
    public int dano;
    public int defesa;
    // modelo ataque
    ModeloAtaque modelo_ataque;
    String[] matriz_ataque_leve;
    String[] matriz_ataque_pesado;
    int id_coisa;

    public Armas(ArmasListas arma){


        this.nome = arma.nome;
        this.forca = arma.forca;
        this.destreza = arma.destreza;
        this.inteligencia = arma.inteligencia;;
        this.fe = arma.fe;

        this.alcance = arma.alcance;
        this.dano = arma.dano;
        this.defesa = arma.defesa;

        this.modelo_ataque = arma.modelo_ataque;
        this.id_coisa = arma.codigo_item;
    }

    public int[][] ataque_leve(){
        return this.modelo_ataque.getLeve();
    }

    public int[][] ataque_pesado(){
        return this.modelo_ataque.getPesada();
    }

    public int getDano() {
        return this.dano;
    }
}
