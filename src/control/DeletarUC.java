package control;

import entity.Mala;
import entity.Recurso;


public class DeletarUC {

    
    public Mala DeletarRecursos(String NomeRecurso, int qtdItens, Mala mala) {
        
        Recurso alvo = mala.buscarRecurso(NomeRecurso);
        if (alvo != null) {
            alvo.registrarDescarte(); 
            mala.removerRecurso(NomeRecurso);
        }
        return mala;
    }
}
