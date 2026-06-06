package boundary;

import control.DeletarUC;
import entity.Mala;
import entity.Recurso;

import javax.swing.JOptionPane;


public class DeletarUI {

    private DeletarUC deletarUC = new DeletarUC();

    public Mala DeletarRecursos(String nomeRecurso, int qtdItens, Mala mala) {
        return deletarUC.DeletarRecursos(nomeRecurso, qtdItens, mala);
    }

    
    public boolean confirmarDescarte(String nomeRecurso, Mala mala) {
        
        Recurso alvo = mala.buscarRecurso(nomeRecurso);
        String aviso = "";
        if (alvo != null && alvo.getDescartes() == 1) {
            aviso = "\n\n⚠ ATENCAO: Este e o 2o descarte! O item ficara INUTILIZADO definitivamente. (RN05)";
        }

        int resposta = JOptionPane.showConfirmDialog(
            null,
            "Deseja descartar o item '" + nomeRecurso + "'?\n"
            + "Ele sera deixado pelo caminho e nao podera ser capturado novamente." + aviso,
            "Descartar Item",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (resposta == JOptionPane.YES_OPTION) {
            deletarUC.DeletarRecursos(nomeRecurso, mala.getQtdItens(), mala);
            return true;
        }
        return false;
    }
}
