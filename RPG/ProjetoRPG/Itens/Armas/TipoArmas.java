package Itens.Armas;

// modelo 1 : ataque básico distância de uma casa, ou duas para ataque pesado
// modelo 2 : ataque básico distância de uma casa, 3 para ataque pesado
// modelo 3 : ataque com duas casas de distância numa reta, quadrado + 1 para atque pesado
// modelo 4 : quadrado para ataque leve, área com um de distância para ataque pesado
// modelo 5 : quina para ataque leve, quadrado mais um para ataque pesado
// modelo 6 : um de distância para ataque leve, cruz para ataque pesado
// modelo 7 : um de distância para ambos ataques
// modelo 8 : capacete de defesa para ataque leve, raio de defesa para ataque pesado ( defesa absoluta)


//Revisar os ataques e modelos para fazer mais lógica
// Padronizar range nos tipos de armas

import Entidades.Entidade;

public enum TipoArmas {
    ESPADAS(ModeloAtaque.M1),
    MACHADOS(ModeloAtaque.M1),
    MARTELOS(ModeloAtaque.M1),
    KATANAS(ModeloAtaque.M2),
    LANCAS(ModeloAtaque.M3),
    ALABARDAS(ModeloAtaque.M4),
    FOICES(ModeloAtaque.M5),
    PUNHOS(ModeloAtaque.M6),
    CAJADOS(ModeloAtaque.M7),
    SELOS(ModeloAtaque.M7),
    ESCUDOS(ModeloAtaque.M8);

    // COLOCAR NÍVEL DE ARMAS, MODELO DE ATAQUE E DURABILIDADE
    //int nivel;
    public ModeloAtaque modelo_ataque;


    TipoArmas(ModeloAtaque molde){
        this.modelo_ataque = molde;

    }

    public ModeloAtaque getModelo_ataque() {
        return modelo_ataque;
    }

}
