package entity;

import java.util.ArrayList;
import java.util.List;


public class Recurso {

    private String Nome;
    private String Poder;
    private String Tipo;
    private int Limite;

    
    private int descartes = 0;

    
    private boolean indisponivel = false;
    
    private boolean ruim = false;
    private String dica;
    private String naoUsado;
    private String usado;

    public Recurso(String nome, String poder, String tipo, int limite) {
        this.Nome   = nome;
        this.Poder  = poder;
        this.Tipo   = tipo;
        this.Limite = limite;
    }

    
    public String getNome()  { return Nome;  }
    public String getPoder() { return Poder; }
    public String getTipo()  { return Tipo;  }
    public int    getLimite(){ return Limite; }

    
    public boolean isDisponivel()    { return !indisponivel; }
    public boolean isIndisponivel()  { return indisponivel;  }
    public int     getDescartes()    { return descartes;     }

    
    public void registrarDescarte() {
        descartes++;
        if (descartes >= 2) {
            indisponivel = true; 
        }
    }

    
    public void tornarIndisponivel() {
        indisponivel = true;
    }

    
    public boolean isRuim() { return ruim; }
    public void setRuim(boolean ruim) { this.ruim = ruim; }

    public String getDica() { return dica; }
    public void setDica(String dica) { this.dica = dica; }

    public String getNaoUsado() { return naoUsado; }
    public void setNaoUsado(String naoUsado) { this.naoUsado = naoUsado; }

    public String getUsado() { return usado; }
    public void setUsado(String usado) { this.usado = usado; }
}
