package Entidades;

import Entidades.Player.Classes.Classes;
import Entidades.Player.Estado;
import Itens.Armas.Armas;
import Itens.Armas.ArmasListas;
import Itens.Armas.Magias.Magias;
import Itens.Armas.PadraoAtaque;
import Itens.Equipados;
import Itens.Equipamentos.Equipamentos;
import Itens.Equipamentos.ListasEquipamentos;
import Mapas.Direcao;
import Mapas.Mapa;

import java.util.List;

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
    protected Equipados equipados;

    public abstract int getCodigoMapa();

    public int[] getPosicao(){
        return this.posicao;
    }
    public void setPosicao(int linha, int coluna) {
        this.posicao = new int[]{linha, coluna};
    }
    public void subir(Mapa mapa) {
        mover(mapa, -1, 0);
    }

    public void descer(Mapa mapa) {
        mover(mapa, 1, 0);
    }

    public void direita(Mapa mapa) {
        mover(mapa, 0, 1);
    }

    public void esquerda(Mapa mapa) {
        mover(mapa, 0, -1);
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
    private void executarAtaque(
            Mapa mapa,
            Direcao direcao,
            Armas arma,
            boolean pesado) {

        if (arma == null) {
            System.out.println("Nenhuma arma equipada nessa mão.");
            return;
        }

        if (direcao == null) {
            return;
        }

        int custo = gasto(arma);

        if (pesado) {
            custo *= 2;
        }

        if (!consumirStamina(custo)) {
            return;
        }

        int[][] padrao = pesado
                ? arma.ataque_pesado()
                : arma.ataque_leve();

        List<Entidade> alvos = mapa.posicionarAtaque(
                this,
                padrao,
                direcao
        );

        for (Entidade alvo : alvos) {
            alvo.receberDanoFisico(arma, this);
        }
    }

    public void atacarArmaDireitaLeve(Mapa mapa, Direcao dir) {
        executarAtaque(
                mapa, dir,
                equipados == null ? null : equipados.arma_atual_dir,
                false
        );
    }

    public void atacarArmaDireitaPesado(Mapa mapa, Direcao dir) {
        executarAtaque(
                mapa, dir,
                equipados == null ? null : equipados.arma_atual_dir,
                true
        );
    }

    public void atacarArmaEsquerdaLeve(Mapa mapa, Direcao dir) {
        executarAtaque(
                mapa, dir,
                equipados == null ? null : equipados.arma_atual_esq,
                false
        );
    }

    public void atacarArmaEsquerdaPesado(Mapa mapa, Direcao dir) {
        executarAtaque(
                mapa, dir,
                equipados == null ? null : equipados.arma_atual_esq,
                true
        );
    }
    public void atacarDesarmado(Mapa mapa, Direcao direcao) {

        if (direcao == null || !consumirStamina(5)) {
            return;
        }

        int[][] ataqueNatural = PadraoAtaque.de(
                ".....",
                "..X..",
                "..A..",
                ".....",
                "....."
        );

        List<Entidade> alvos = mapa.posicionarAtaque(
                this,
                ataqueNatural,
                direcao
        );

        int dano = Math.max(1, this.getMultiplicadorFisico());

        for (Entidade alvo : alvos) {
            alvo.receberDanoFisico(dano);
        }
    }
    public abstract int getMultiplicadorFisico();
    public abstract int getMultiplicadorMagico();

    public void receberDanoFisico(Armas arma_usada, Entidade atacante) {

        if (arma_usada == null || atacante == null) {
            return;
        }

        int dano = arma_usada.getDano()
                * atacante.getMultiplicadorFisico();

        receberDanoFisico(dano);
    }

    public void receberDanoFisico(int danoBruto) {

        int defesa = calcularDefesaFisica();
        int danoReal = Math.max(0, danoBruto - defesa);

        this.vida_atual = Math.max(0, this.vida_atual - danoReal);

        if (this.vida_atual == 0) {
            this.estado_atual = Estado.MORTO;
            System.out.println(this.nome + " foi derrotado.");
        }
    }

    public int calcularDefesaFisica() {

        if (this.equipados == null) {
            return 0;
        }

        int soma = 0;
        int quantidade = 0;

        Equipamentos[] armaduras = {
                equipados.capacete_atual,
                equipados.peitoral_atual,
                equipados.luvas_atual,
                equipados.calcas_atual,
                equipados.botas_atual
        };

        for (Equipamentos equipamento : armaduras) {

            if (equipamento != null) {
                soma += equipamento.def_fis;
                quantidade++;
            }
        }

        return quantidade == 0 ? 0 : soma / quantidade;
    }
    public int calcularDefesaMagica() {

        if (this.equipados == null) {
            return 0;
        }

        int soma = 0;
        int quantidade = 0;

        Equipamentos[] armaduras = {
                equipados.capacete_atual,
                equipados.peitoral_atual,
                equipados.luvas_atual,
                equipados.calcas_atual,
                equipados.botas_atual
        };

        for (Equipamentos equipamento : armaduras) {

            if (equipamento != null) {
                soma += equipamento.def_mag;
                quantidade++;
            }
        }

        return quantidade == 0 ? 0 : soma / quantidade;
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
    public boolean estaVivo() {
        return this.vida_atual > 0 && this.estado_atual != Estado.MORTO;
    }

    public boolean temArmaDireita() {
        return this.equipados != null
                && this.equipados.arma_atual_dir != null;
    }

    public boolean temStaminaParaAtaqueDireita(boolean pesado) {

        if (!temArmaDireita()) {
            return false;
        }

        int custo = gasto(this.equipados.arma_atual_dir);

        if (pesado) {
            custo *= 2;
        }

        return this.stamina_atual >= custo;
    }

    public void recuperarStamina(int quantidade) {
        this.stamina_atual = Math.min(
                this.stamina_max,
                this.stamina_atual + quantidade
        );
    }

    private boolean consumirStamina(int quantidade) {

        if (this.stamina_atual < quantidade) {
            System.out.println(this.nome + " não possui stamina suficiente.");
            return false;
        }

        this.stamina_atual -= quantidade;
        return true;
    }
}
