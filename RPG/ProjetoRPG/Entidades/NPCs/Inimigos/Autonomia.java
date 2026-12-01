public class Autonomia {
    public void decidirAcao(Inimigo inimigo, Mapa mapa){
        Player jogador = mapa.getPlayer();
        if (jogador == null){
            return;
        }
        int distancia = calcularDistancia(
            inimigo.getPosicao(),
            jogador.getPosicao()
        );
        if ( distancia<=inimigo.getAlacenceAtaque()) {
            inimigo.atacar
        }
    }
}