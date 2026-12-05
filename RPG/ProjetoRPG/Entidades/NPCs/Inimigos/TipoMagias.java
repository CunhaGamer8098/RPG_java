package Entidades.NPCs.Inimigos;

//Modelo 1 projetil que para após ultrapassar o range
//Modelo 2 ataque que pega as 3 casas da frente do personagem
//modelo 3 Ocorre na área selecionada quanto maior mais se aproxima de um círculo

import Itens.Magias.ModeloMagias;

public enum TipoMagias {
    PROJETIL_LONGO(ModeloMagias.M1),
    ATAQUE_CORPO(ModeloMagias.M2),
    ATAQUE_AREA(ModeloMagias.M3),
    CURA(ModeloMagias.M4),// destinar o encantamento para mais de uma pessoa com direito a repetição
    FORTALECIMENTOS(ModeloMagias.M4); // destinar o encantamento para mais de uma pessoa com direito a repetição

    public ModeloMagias modelo_magia;

    TipoMagias(ModeloMagias modelo_magia){
        this.modelo_magia = modelo_magia;
    }
}