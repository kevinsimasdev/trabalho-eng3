package control;

import entity.Mala;
import entity.Recurso;


public class RecursoUC {

    
    private int maUsosRecurso = 0;

    
    public void AplicaExclusao(Mala mala) {
        
        for (Recurso r : mala.getRecursos()) {
            r.tornarIndisponivel();
        }
        mala.limparTudo();
    }

    
    public void AplicaLimite(Mala mala, Recurso recurso) {
        
    }

    public void registrarMaUso() {
        maUsosRecurso++;
    }

    
    public boolean podeCapturar() {
        return maUsosRecurso < 2;
    }

    public int getMaUsosRecurso() { return maUsosRecurso; }
}
