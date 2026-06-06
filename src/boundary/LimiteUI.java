package boundary;

import control.LimiteUC;
import entity.Mala;
import entity.Recurso;

import javax.swing.JOptionPane;


public class LimiteUI {

    private LimiteUC limiteUC = new LimiteUC();

    public void AplicaLimite(Mala mala, Recurso recurso) {
        limiteUC.AplicaLimite(mala, recurso);
    }

    
    public void exibirMalaCheia() {
        JOptionPane.showMessageDialog(
            null,
            "⚠ LIMITE ATINGIDO!\n\nSua mala esta cheia (5/5 recursos).\nDescarte um item antes de capturar outro.",
            "Mala Cheia",
            JOptionPane.WARNING_MESSAGE
        );
    }

    
    public void exibirMalaVazia() {
        JOptionPane.showMessageDialog(
            null,
            "⚠ Sua mala esta vazia!\nNenhum recurso disponivel para uso.",
            "Mala Vazia",
            JOptionPane.WARNING_MESSAGE
        );
    }
}
