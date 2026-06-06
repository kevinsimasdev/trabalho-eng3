package control;

import entity.Mala;
import entity.Recurso;


public class LimiteUC {

    
    private int maUsos = 0;

    
    public void AplicaLimite(Mala mala, Recurso recurso) {
        if (mala.estaCheia()) {
            
            return; 
        }
        
        MalaUC malaUC = new MalaUC();
        malaUC.AdicionarRecurso(mala, recurso);
    }

    
    public void registrarMaEscolha() {
        maUsos++;
    }

    public int getMaUsos() { return maUsos; }
}
