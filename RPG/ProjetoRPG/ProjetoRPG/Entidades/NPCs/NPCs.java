package Entidades.NPCs;

//import Lista_Inimigos;
//import Lista_Bosses;
//import Entidades.NPCs.Lista_Ferreiros;
//import Entidades.NPCs.Lista_Vendedores;

import Entidades.Entidade;

public abstract class NPCs extends Entidade {
    @Override
    public abstract int getCodigoMapa();
    public abstract void escolherAcao();
}