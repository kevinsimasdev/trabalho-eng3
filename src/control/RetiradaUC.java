package control;

import entity.Mala;
import entity.PenalidadeImpl;


public class RetiradaUC {

    
    public Mala RetiradaRecursos(String NomeRecurso, Mala mala) {
        mala.removerRecurso(NomeRecurso);
        return mala;
    }

    
    public void aplicarPenalidadeMaEscolha(Mala mala) {
        PenalidadeImpl penalidade = new PenalidadeImpl(mala);
        penalidade.AplicarPenalidade(); 
    }
}
