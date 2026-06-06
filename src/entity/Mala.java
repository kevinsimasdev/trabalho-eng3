package entity;

import java.util.ArrayList;
import java.util.List;


public class Mala {

    private int QtdItens = 0;
    private String NomeRecurso = "";

    private List<Recurso> recursos = new ArrayList<>();
    private static final int LIMITE_MAXIMO = 5; 

    
    public int    getQtdItens()      { return QtdItens;     }
    public String getNomeRecurso()   { return NomeRecurso;  }
    public List<Recurso> getRecursos(){ return recursos;    }
    public int    getLimiteMaximo()  { return LIMITE_MAXIMO; }

    
    public boolean adicionarRecurso(Recurso r) {
        if (QtdItens < LIMITE_MAXIMO) {
            recursos.add(r);
            QtdItens++;
            NomeRecurso = r.getNome();
            return true;
        }
        return false; 
    }

    
    public boolean removerRecurso(String nomeRecurso) {
        for (Recurso r : recursos) {
            if (r.getNome().equalsIgnoreCase(nomeRecurso)) {
                recursos.remove(r);
                QtdItens--;
                return true;
            }
        }
        return false;
    }

    
    public void limparTudo() {
        recursos.clear();
        QtdItens = 0;
        NomeRecurso = "";
    }

    public boolean estaCheia() { return QtdItens >= LIMITE_MAXIMO; }
    public boolean estaVazia() { return QtdItens == 0; }

    
    public Recurso buscarRecurso(String nome) {
        for (Recurso r : recursos) {
            if (r.getNome().equalsIgnoreCase(nome)) return r;
        }
        return null;
    }
}
