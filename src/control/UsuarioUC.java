package control;

import entity.Mala;
import entity.Recurso;
import entity.Usuario;


public class UsuarioUC {

    
    public void CapturaRecurso(Usuario usuario, Mala mala, Recurso recurso) {
        
        Recurso r = usuario.GetRecurso(recurso);

        
        LimiteUC limiteUC = new LimiteUC();
        limiteUC.AplicaLimite(mala, r);
    }
}
