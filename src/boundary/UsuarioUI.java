package boundary;

import control.UsuarioUC;
import entity.Mala;
import entity.Recurso;
import entity.Usuario;

import javax.swing.JOptionPane;


public class UsuarioUI {

    private UsuarioUC usuarioUC = new UsuarioUC();

    
    public void CapturaRecurso(Usuario u, Mala m, Recurso r) {
        usuarioUC.CapturaRecurso(u, m, r);
    }

    
    public void exibirBoasVindas(String nomeUsuario) {
        JOptionPane.showMessageDialog(
            null,
            "Bem-vindo, " + nomeUsuario + "!\n\n"
            + "Sua princesa foi raptada e esta presa no topo de um castelo!\n"
            + "Colete recursos, gerencie sua mala e chegue ao castelo para resgate-la!\n\n"
            + "Limite da mala: 5 recursos  |  Regra especial: Corda tem regras proprias.",
            "Resgate da Princesa",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}
