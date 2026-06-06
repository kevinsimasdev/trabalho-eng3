package boundary;

import control.RecursoUC;
import entity.Mala;
import entity.Recurso;

import javax.swing.JOptionPane;


public class RecursoUI {

    private RecursoUC recursoUC = new RecursoUC();

    public void AplicaExclusao(Mala mala) {
        recursoUC.AplicaExclusao(mala);
    }

    
    public void exibirEspecificacoes(Recurso recurso) {
        String status = recurso.isDisponivel() ? "DISPONIVEL" : "INDISPONIVEL";
        String descartes = recurso.getDescartes() + " / 2 descartes permitidos";

        JOptionPane.showMessageDialog(
            null,
            "=== ESPECIFICACOES DO RECURSO ===\n\n"
            + "Nome   : " + recurso.getNome()  + "\n"
            + "Poder  : " + recurso.getPoder() + "\n"
            + "Tipo   : " + recurso.getTipo()  + "\n"
            + "Limite : " + recurso.getLimite() + "\n"
            + "Status : " + status + "\n"
            + "Descartes: " + descartes,
            "Recurso — " + recurso.getNome(),
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    
    public void exibirRecursoIndisponivel(String nomeRecurso) {
        JOptionPane.showMessageDialog(
            null,
            "O item '" + nomeRecurso + "' nao pode mais ser capturado ou utilizado!\n"
            + "(RN04 / RN05 — limite de mas escolhas atingido)",
            "Recurso Indisponivel",
            JOptionPane.ERROR_MESSAGE
        );
    }
}
