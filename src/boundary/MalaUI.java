package boundary;

import control.MalaUC;
import entity.Mala;
import entity.Recurso;

import javax.swing.JOptionPane;


public class MalaUI {

    private MalaUC malaUC = new MalaUC();

    public void AdicionarRecurso(Mala mala, Recurso recurso) {
        malaUC.AdicionarRecurso(mala, recurso);
    }

    
    public String exibirMala(Mala mala) {
        if (mala.estaVazia()) {
            JOptionPane.showMessageDialog(
                null,
                "Sua mala esta vazia! Nenhum recurso capturado.",
                "Mala de Recursos",
                JOptionPane.INFORMATION_MESSAGE
            );
            return null;
        }

        
        String[] opcoes = new String[mala.getQtdItens()];
        for (int i = 0; i < mala.getRecursos().size(); i++) {
            Recurso r = mala.getRecursos().get(i);
            opcoes[i] = r.getNome() + "  [" + r.getTipo() + "]  |  Poder: " + r.getPoder();
        }

        String titulo = "Mala de Recursos  (" + mala.getQtdItens() + " / " + mala.getLimiteMaximo() + ")";
        String selecionado = (String) JOptionPane.showInputDialog(
            null,
            "Selecione um recurso para ver detalhes ou gerenciar:",
            titulo,
            JOptionPane.PLAIN_MESSAGE,
            null,
            opcoes,
            opcoes[0]
        );

        if (selecionado == null) return null;

        
        return selecionado.split("  ")[0].trim();
    }

    
    public void exibirResumo(Mala mala) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== MALA DE RECURSOS ===\n");
        sb.append("Itens: ").append(mala.getQtdItens()).append(" / ").append(mala.getLimiteMaximo()).append("\n\n");
        if (mala.estaVazia()) {
            sb.append("(vazia)");
        } else {
            for (Recurso r : mala.getRecursos()) {
                sb.append("  - ").append(r.getNome())
                  .append("  |  ").append(r.getPoder()).append("\n");
            }
        }
        JOptionPane.showMessageDialog(null, sb.toString(), "Mala de Recursos", JOptionPane.INFORMATION_MESSAGE);
    }
}
