package boundary;

import control.RetiradaUC;
import entity.Mala;

import javax.swing.JOptionPane;


public class RetiradaUI {

    private RetiradaUC retiradaUC = new RetiradaUC();

    public Mala RetiradaRecursos(String nomeRecurso, Mala mala) {
        return retiradaUC.RetiradaRecursos(nomeRecurso, mala);
    }

    
    public boolean confirmarPenalidadeMaEscolha(Mala mala) {
        int resposta = JOptionPane.showConfirmDialog(
            null,
            "MA ESCOLHA DETECTADA!\n\n"
            + "Para resgatar o item Corda, voce devera abandonar TODOS os\n"
            + "seus recursos atuais (" + mala.getQtdItens() + " itens).\n\n"
            + "Esses recursos serao inutilizados e NAO poderao ser capturados novamente.\n\n"
            + "Deseja aceitar a penalidade e resgatar a Corda?",
            "Penalidade — Ma Escolha",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (resposta == JOptionPane.YES_OPTION) {
            retiradaUC.aplicarPenalidadeMaEscolha(mala);
            JOptionPane.showMessageDialog(
                null,
                "Penalidade aplicada! Todos os seus recursos foram perdidos.\nA Corda foi resgatada.",
                "Penalidade Aplicada",
                JOptionPane.INFORMATION_MESSAGE
            );
            return true;
        }
        return false;
    }
}
