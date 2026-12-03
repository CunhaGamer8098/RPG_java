package Entidades.Player;

import Entidades.Entidade;
import Entidades.Player.Classes.Classes;
import Mapas.Direcao;
import Mapas.Mapa;

import java.util.Scanner;

public abstract class Personagem extends Entidade {
    Scanner scanner = new Scanner(System.in);
    // Variáveis coringas de personagens, que variam de acordo com a classe e status

    protected int experiencia;
    protected Classes classe_personagem;


    public Personagem(String nome, int[] posicao, Classes classe){
        this.nome = nome;
        this.posicao = posicao;
        this.classe_personagem = classe;

        // Variáveis Comuns aos Personagens
        this.estado_atual = Estado.VIVO;
        this.experiencia = 0;
    }
    @Override
    public int getCodigoMapa() {
        return 2;
    }

    @Override
    public void escolherAcao(Mapa mapa) {

        System.out.println("1 - Movimentar");
        System.out.println("2 - Atacar");
        System.out.println("3 - Dados");

        int escolha = scanner.nextInt();

        switch (escolha) {

            case 1:
                movimentar(mapa);
                break;

            case 2:
                atacar(mapa);
                break;

            case 3:
                printarDados();
                break;

            default:
                System.out.println("Opção inválida.");
                break;
        }
    }
    public void movimentar(Mapa mapa){
        System.out.println("1 - Para cima");
        System.out.println("2 - Para baixo");
        System.out.println("3 - Para esquerda");
        System.out.println("4 - Para direita");
        int entrada = scanner.nextInt();
        switch(entrada){
            case 1:
                subir(mapa);
                break;
            case 2:
                descer(mapa);
                break;
            case 3:
                esquerda(mapa);
                break;
            default:
                direita(mapa);
                break;
        }
        mapa.posicionarCriaturas();
    }
    public abstract void printarDados();
    public void atacar(Mapa mapa){
        System.out.println("1 - Ataque leve Direita");
        System.out.println("2 - Ataque leve Esquerda");
        System.out.println("3 - Ataque pesado Direita");
        System.out.println("4 - Ataque pesado Esquerda");
        int entrada = scanner.nextInt();

        switch(entrada){
            case 2:
                atacarArmaEsquerdaLeve(mapa, orientacao());
                break;
            case 3:
                atacarArmaDireitaPesado(mapa, orientacao());
                break;
            case 4:
                atacarArmaEsquerdaPesado(mapa, orientacao());
                break;
            default:
                atacarArmaDireitaLeve(mapa, orientacao());
                break;
        }
    }
    public Direcao orientacao(){
        System.out.println("1 - Para cima");
        System.out.println("2 - Para baixo");
        System.out.println("3 - Para esquerda");
        System.out.println("4 - Para direita");
        int entrada = scanner.nextInt();
        switch(entrada){
            case 1:
                return Direcao.CIMA;
            case 2:
                return Direcao.BAIXO;
            case 3:
                return Direcao.ESQUERDA;
            default:
                return Direcao.DIREITA;
        }
    }



}
