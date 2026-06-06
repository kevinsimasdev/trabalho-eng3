package entity;


public class Usuario {

    private String Nome;
    private Mala mala;

    public Usuario(String nome, Mala mala) {
        this.Nome = nome;
        this.mala = mala;
    }

    
    public Recurso GetRecurso(Recurso recurso) {
        return recurso;
    }

    public String getNome() { return Nome; }
    public Mala   getMala() { return mala; }
}
