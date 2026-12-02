package Entidades.Player.Classes;
import Entidades.Player.Personagem;
import Itens.Armas.ArmasListas;
import Itens.Equipados;
import Itens.Equipamentos.ListasEquipamentos;

import java.util.ArrayList;
import java.util.Scanner;

public class Player extends Personagem {
    Scanner scanner = new Scanner(System.in);
    // Atributos de Utilidade
    protected int vigor;
    protected int mente;
    protected int resistencia;

    // Atributos de Dano e desempenho
    protected int forca;
    protected int destreza;
    protected int inteligencia;
    protected int fe;
    protected int arcano;

    //Itens e Inventário
    protected Equipados equipados;
    //protected Inventario inventario;


    // variáveis para cada parte
    ArmasListas armaDir, armaEsq;
    ListasEquipamentos capacete, peitoral, luvas, calcas, botas;

    public Player(String nome, int[] posicao, Classes classe){
        super(nome, posicao, classe);
        // Define os Atributos do personagem
        // Utilidade
        this.vigor = classe.vigor;
        this.mente = classe.mente;
        this.resistencia = classe.resistencia;
        // Desempenho
        this.forca = classe.forca;
        this.destreza = classe.destreza;
        this.inteligencia = classe.inteligencia;
        this.fe = classe.fe;
        this.arcano = classe.arcano;
        this.vida_max = (this.vigor*35);
        this.vida_atual = this.vida_max;
        this.stamina_max = (this.resistencia*30);
        this.stamina_atual = this.stamina_max;
        this.mana_max = (this.mente*25);
        this.mana_atual = this.mana_max;
        this.nivel = classe.nivel;

        this.equipados = classe.kit.criar();
        //this.inventario =

        this.armaDir = classe.kit.armaDir;
        this.armaEsq = classe.kit.armaEsq;
        this.capacete = classe.kit.capacete;
        this.peitoral = classe.kit.peitoral;
        this.luvas = classe.kit.luvas;
        this.calcas = classe.kit.calcas;
        this.botas = classe.kit.botas;
        this.experiencia = 0;
    }

    // TESTE DE FUNCIONAMENTO CÓDIGO VIA IA
    @Override
    public void printarDados() {
        System.out.println("========================================");
        System.out.println("          DADOS DO PERSONAGEM           ");
        System.out.println("========================================");
        System.out.println("Nome: " + this.nome);
        System.out.println("Classe: " + (this.classe_personagem != null ? this.classe_personagem : "Nenhuma"));
        System.out.println("Nível: " + this.nivel);
        System.out.println("Experiência: " + this.experiencia);
        // Tratamento para o estado atual (caso seja um objeto ou enum)
        System.out.println("Estado Atual: " + (this.estado_atual != null ? this.estado_atual : "Normal"));
        // Tratamento para o array de posição [x, y]
        if (this.posicao != null && this.posicao.length >= 2) {
            System.out.println("Posição: X=" + this.posicao[0] + ", Y=" + this.posicao[1]);
        } else {
            System.out.println("Posição: Desconhecida");
        }
        System.out.println("----------------------------------------");
        System.out.println("ATRIBUTOS VITAIS:");
        System.out.println("Vida: " + this.vida_atual + " / " + this.vida_max);
        System.out.println("Stamina: " + this.stamina_atual + " / " + this.stamina_max);
        System.out.println("Mana: " + this.mana_atual + " / " + this.mana_max);
        System.out.println("----------------------------------------");
        System.out.println("ESTATÍSTICAS:");
        System.out.println("Força: " + this.vigor);
        System.out.println("Mente: " + this.mente);
        System.out.println("Resistência: " + this.resistencia);
        System.out.println("Força: " + this.forca);
        System.out.println("Destreza: " + this.destreza);
        System.out.println("Inteligência: " + this.inteligencia);
        System.out.println("Fé: " + this.fe);
        System.out.println("Arcano: " + this.arcano);
        System.out.println("========================================");
        System.out.println("Mão direita: "+ (this.armaDir != null ? this.armaDir.getNome() : "Vazio"));
        System.out.println("Mão esquerda: "+ (this.armaEsq != null ? this.armaEsq.getNome() : "Vazio"));
        System.out.println("Capacete: "+ (this.capacete != null ? this.capacete.getNome() : "Vazio"));
        System.out.println("Peitoral: "+ (this.peitoral != null ? this.peitoral.getNome() : "Vazio"));
        System.out.println("Luvas: "+ (this.luvas != null ? this.luvas.getNome() : "Vazio"));
        System.out.println("Calças: "+ (this.calcas != null ? this.calcas.getNome() : "Vazio"));
        System.out.println("Botas: "+ (this.botas != null ? this.botas.getNome() : "Vazio"));
    }
    public void verificarNivel(){
        int min_exp_atual = this.nivel*100;
        String selecao;
        if (this.experiencia>=min_exp_atual){
            while (this.experiencia>=min_exp_atual){
                this.nivel = this.nivel+1;
                System.out.println("Selecione onde o ponto será colocado.");
                selecao = scanner.nextLine().trim().toUpperCase();
            try {
                // Converte para maiúsculo para evitar erro se o usuário digitar em minúsculo
                Atributo atributoEscolhido = Atributo.valueOf(selecao.trim().toUpperCase());

                switch (atributoEscolhido) {
                    case VIGOR:
                        this.vigor++;
                        break;
                    case MENTE:
                        this.mente++;
                        break;
                    case RESISTENCIA:
                        this.resistencia++;
                        break;
                    case FORCA:
                        this.forca++;
                        break;
                    case DESTREZA:
                        this.destreza++;
                        break;
                    case INTELIGENCIA:
                        this.inteligencia++;
                        break;
                    case FE:
                        this.fe++;
                        break;
                    case ARCANO:
                        this.arcano++;
                        break;
                }
            } catch (IllegalArgumentException e) {
                // Substitui o 'default', pois o valueOf() falha antes de entrar no switch
                System.out.println("Atributo inválido selecionado.");
            }

                min_exp_atual = this.nivel*100;
            }
        }
    }
    @Override
    public int getMultiplicadorFisico() { return this.forca + this.destreza; }

    @Override
    public int getMultiplicadorMagico() { return this.inteligencia + this.fe; }


}