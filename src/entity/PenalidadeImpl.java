package entity;


public class PenalidadeImpl implements Penalidade {

    private Mala mala;

    public PenalidadeImpl(Mala mala) {
        this.mala = mala;
    }

    
    @Override
    public void AplicarPenalidade() {
        
        for (Recurso r : mala.getRecursos()) {
            r.tornarIndisponivel();
        }
        mala.limparTudo(); 
    }
}
