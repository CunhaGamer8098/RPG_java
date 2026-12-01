package Entidades;

import Entidades.Player.Classes.Classes;
import Entidades.Player.Estado;
import Itens.Armas.Armas;
import Itens.Armas.ArmasListas;
import Itens.Armas.Magias.Magias;
import Itens.Equipados;
import Itens.Equipamentos.Equipamentos;
import Itens.Equipamentos.ListasEquipamentos;
import Mapas.Direcao;
import Mapas.Mapa;

public abstract class Entidade {

    public String nome;
    protected Estado estado_atual;
    public int nivel;
    public int[] posicao;
    protected int vida_max;
    protected int vida_atual;
    protected int stamina_max;
    protected int stamina_atual;
    protected int mana_max;
    protected int mana_atual;
    Equipados equipado;

    public abstract int getCodigoMapa();

    public int[] getPosicao(){
        return this.posicao;
    }
    public void setPosicao(int linha, int coluna) {
        this.posicao = new int[]{linha, coluna};
    }
    public void subir(Mapa mapa) {
        mover(mapa, 0, -1);
    }

    public void descer(Mapa mapa) {
        mover(mapa, 0, 1);
    }

    public void direita(Mapa mapa) {
        mover(mapa, 1, 0);
    }

    public void esquerda(Mapa mapa) {
        mover(mapa, -1, 0);
    }
    private void mover(Mapa mapa, int deltaLinha, int deltaColuna) {

        int linha = this.posicao[0] + deltaLinha;
        int coluna = this.posicao[1] + deltaColuna;

        if (mapa.posicaoValida(linha, coluna)) {
            setPosicao(linha, coluna);
        }
    }
    public int gasto(Armas arma){
        int gasto_total = arma.destreza + arma.forca + arma.defesa;
        return gasto_total;
    }
    public void atacarArmaDireitaLeve(Mapa mapa, Direcao dir){
        if (this.equipado.arma_atual_dir == null){
            System.out.println("sem ataque definido");
        }
        else{
            int[][] matriz = this.equipado.arma_atual_dir.ataque_leve();
            mapa.posicionarAtaque(this, matriz, dir);
            this.stamina_atual = this.stamina_atual - gasto(this.equipado.arma_atual_dir);
        }
    }
    public void atacarArmaDireitaPesado(Mapa mapa, Direcao dir){
        if (this.equipado.arma_atual_dir == null){
            System.out.println("sem ataque definido");
        }
        else{
            int[][] matriz = this.equipado.arma_atual_dir.ataque_pesado();
            mapa.posicionarAtaque(this, matriz, dir);
            this.stamina_atual = this.stamina_atual - 2*gasto(this.equipado.arma_atual_dir);
        }
    }
    public void atacarArmaEsquerdaLeve(Mapa mapa, Direcao dir){
        if (this.equipado.arma_atual_esq == null){
            System.out.println("sem ataque definido");
        }
        else{
            int[][] matriz = this.equipado.arma_atual_esq.ataque_leve();
            mapa.posicionarAtaque(this, matriz, dir);
            this.stamina_atual = this.stamina_atual - gasto(this.equipado.arma_atual_esq);

        }
    }
    public void atacarArmaEsquerdaPesado(Mapa mapa, Direcao dir){
        if (this.equipado.arma_atual_esq == null){
            System.out.println("sem ataque definido");
        }
        else{
            int[][] matriz = this.equipado.arma_atual_esq.ataque_pesado();
            mapa.posicionarAtaque(this, matriz, dir);
            this.stamina_atual = this.stamina_atual - 2*gasto(this.equipado.arma_atual_esq);
        }
    }
    public abstract int getMultiplicadorFisico();
    public abstract int getMultiplicadorMagico();

    public void receberDanoFisico(Armas arma_usada, Entidade atacante){   // era "Arma"
        int dano_real = arma_usada.getDano() * atacante.getMultiplicadorFisico();
        int defesa_real = calcularDefesaFisica();
        if (dano_real <= defesa_real){
            System.out.println("Nenhum dano foi causado");
        }
        else{
            this.vida_atual = this.vida_atual + defesa_real - dano_real;
        }
    }
    public int calcularDefesaFisica(){
        return (this.equipado.capacete_atual.def_fis +
                this.equipado.peitoral_atual.def_fis +
                this.equipado.luvas_atual.def_fis +
                this.equipado.calcas_atual.def_fis +
                this.equipado.botas_atual.def_fis) / 5;
    }
    public int calcularDefesaMagica(){
        return (this.equipado.capacete_atual.def_mag +
                this.equipado.peitoral_atual.def_mag +
                this.equipado.luvas_atual.def_mag +
                this.equipado.calcas_atual.def_mag +
                this.equipado.botas_atual.def_mag) / 5;
    }

    public void receberDanoMagico(Magias magia_usada, Entidade atacante){  // era "Magia"
        int dano_real = magia_usada.getDano() * atacante.getMultiplicadorMagico();  // era "+"
        int defesa_real = calcularDefesaMagica();
        if (dano_real <= defesa_real){
            System.out.println("Nenhum dano foi causado");
        }
        else{
            this.vida_atual = this.vida_atual + defesa_real - dano_real;
        }
    }
    public abstract void escolherAcao(Mapa mapa);
}
