package Entidades.NPCs.Inimigos;

public class Inimigo extends NPCs{
    public int[] getPosicao(){
        return this.posicao;
    }
    public void perseguir(Entidade jogador, Mapa mapa){
        Direcao movimento = mapa.calcularDirecao(jogador, this);
        switch (movimento){
            case Direcao.CIMA:
                this.subir();
                break;
            case Direcao.BAIXO:
                this.descer();
                break;
            case Direcao.ESQUERDA:
                this.esquerda();
                break;
            case Direcao.DIREITA:
                this.direita();
                break;
        }
    }
}