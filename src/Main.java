import boundary.*;
import control.*;
import entity.*;

import javax.swing.JOptionPane;
import javax.swing.UIManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Main {

    
    
    
    private static Mala    mala;
    private static Usuario usuario;

    
    private static UsuarioUI  usuarioUI  = new UsuarioUI();
    private static LimiteUI   limiteUI   = new LimiteUI();
    private static RecursoUI  recursoUI  = new RecursoUI();
    private static MalaUI     malaUI     = new MalaUI();
    private static DeletarUI  deletarUI  = new DeletarUI();

    private static List<Recurso> recursosDisponiveis = new ArrayList<>();
    private static List<String> dicasDaTaverna = new ArrayList<>();

    
    
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        mala = new Mala();

        String nome = JOptionPane.showInputDialog(
            null,
            "Digite o nome do Aventureiro:",
            "Preparacao para a Masmorra",
            JOptionPane.QUESTION_MESSAGE
        );
        if (nome == null || nome.trim().isEmpty()) nome = "Aventureiro";
        usuario = new Usuario(nome.trim(), mala);

        JOptionPane.showMessageDialog(
            null,
            "Bem-vindo, " + usuario.getNome() + "!\n\n"
            + "Voce precisa invadir a Masmorra do Castelo.\n"
            + "No armorial, ha 6 itens disponiveis. Porem, dizem que\n"
            + "2 deles estao com serios defeitos (Mas Escolhas)!\n\n"
            + "O seu objetivo e ler as dicas da taverna, escolher\n"
            + "cuidadosamente seus itens (precisa de pelo menos 4 itens) e seguir viagem.\n"
            + "Cuidado: Se levar 2 itens defeituosos, sera o seu fim!\n"
            + "Limite da mala: 5 itens.",
            "Resgate da Princesa - A Preparacao",
            JOptionPane.INFORMATION_MESSAGE
        );

        inicializarItensSorteados();

        
        loopPrincipal();
    }

    
    
    
    private static void inicializarItensSorteados() {
        
        Recurso escudo = new Recurso("Escudo", "Protege contra projeteis", "Equipamento", 5);
        Recurso corda = new Recurso("Corda", "Descer abismos", "Ferramenta", 5);
        Recurso tocha = new Recurso("Tocha", "Ilumina a escuridao", "Ferramenta", 5);
        Recurso espada = new Recurso("Espada", "Derrota inimigos", "Arma", 5);
        Recurso pocao = new Recurso("Pocao", "Cura venenos", "Consumivel", 5);
        Recurso mapa = new Recurso("Mapa", "Navegar o labirinto", "Utilitario", 5);

        recursosDisponiveis.add(escudo);
        recursosDisponiveis.add(corda);
        recursosDisponiveis.add(tocha);
        recursosDisponiveis.add(espada);
        recursosDisponiveis.add(pocao);
        recursosDisponiveis.add(mapa);

        
        List<Recurso> sorteio = new ArrayList<>(recursosDisponiveis);
        Collections.shuffle(sorteio);
        sorteio.get(0).setRuim(true);
        sorteio.get(1).setRuim(true);

        
        java.util.Random rng = new java.util.Random();
        for (Recurso r : recursosDisponiveis) {
            String dicaAmbiente = "";
            String[] dicasBoas = new String[3];

            switch (r.getNome()) {
                case "Escudo":
                    dicaAmbiente = "Esqueletos foram vistos na masmorra...";
                    dicasBoas[0] = "O armeiro estava se gabando de uma obra-prima defensiva.";
                    dicasBoas[1] = "A forja local trabalhou muito com aco reforcado esta semana.";
                    dicasBoas[2] = "Ouvi dizer que um equipamento pesado muito resistente chegou ao armorial.";
                    r.setUsado("O escudo protegeu contra as flechas perfeitamente!");
                    r.setNaoUsado("O escudo era de pessima qualidade e foi quebrado pelas flechas!");
                    break;
                case "Corda":
                    dicaAmbiente = "Ha um abismo perigoso escondido na caverna...";
                    dicasBoas[0] = "Um famoso alpinista doou seu material de confianca para o resgate.";
                    dicasBoas[1] = "As tecelas da vila usaram um material muito grosso e confiavel nas tramas.";
                    dicasBoas[2] = "Alguem deixou rolos enormes e resistentes perto da entrada.";
                    r.setUsado("Voce usou a corda para descer o abismo com seguranca.");
                    r.setNaoUsado("A corda desfiada arrebentou e voce sofreu uma queda grave!");
                    break;
                case "Tocha":
                    dicaAmbiente = "Os corredores la embaixo sao de um breu total...";
                    dicasBoas[0] = "O suprimento de oleo e resina inflamavel esta em otimas condicoes.";
                    dicasBoas[1] = "Vi lenhas preparadas que demorariam horas para se apagar.";
                    dicasBoas[2] = "Alguem preparou hastes inflamaveis perfeitas para locais fechados.";
                    r.setUsado("A tocha iluminou os tuneis e evitou emboscadas.");
                    r.setNaoUsado("A tocha molhada nao acendeu, deixando voce no escuro com monstros!");
                    break;
                case "Espada":
                    dicaAmbiente = "Goblins estao protegendo os corredores de perto...";
                    dicasBoas[0] = "A pedra de amolar foi usada intensamente durante toda a noite.";
                    dicasBoas[1] = "A luz refletiu em um metal muito afiado que acabou de ser forjado.";
                    dicasBoas[2] = "Os guardas cochicharam sobre uma arma perfeitamente balanceada.";
                    r.setUsado("Sua espada afiada derrotou os goblins rapidamente.");
                    r.setNaoUsado("A espada enferrujada quebrou no primeiro impacto contra o goblin!");
                    break;
                case "Pocao":
                    dicaAmbiente = "O ar do calabouco esta ameacadoramente toxico...";
                    dicasBoas[0] = "O boticario garantiu que sua ultima mistura liquida e infalivel.";
                    dicasBoas[1] = "Senti um cheiro de ervas medicinais muito puras vindo dos frascos.";
                    dicasBoas[2] = "Alguem engarrafou uma substancia limpida que afasta enjoo e males.";
                    r.setUsado("A pocao limpida curou o veneno que voce acidentalmente tocou.");
                    r.setNaoUsado("A pocao estragada causou uma intoxicacao severa que paralisou voce!");
                    break;
                case "Mapa":
                    dicaAmbiente = "As passagens internas parecem um labirinto sem saida...";
                    dicasBoas[0] = "Um velho sabio deixou anotacoes muito precisas antes de sumir.";
                    dicasBoas[1] = "Encontrei pergaminhos novos onde a tinta e vivida e inconfundivel.";
                    dicasBoas[2] = "Alguem que explorou o castelo antes registrou a rota de forma perfeita.";
                    r.setUsado("O mapa preciso guiou voce perfeitamente ate o topo do castelo.");
                    r.setNaoUsado("O mapa borrado te fez andar em circulos direto para uma armadilha!");
                    break;
            }

            
            if (!r.isRuim()) {
                
                String dicaSorteada = dicasBoas[rng.nextInt(dicasBoas.length)];
                
                String dicaFinal = "- " + dicaAmbiente;
                r.setDica(dicaFinal);
                dicasDaTaverna.add(dicaFinal);
            }
        }
    }

    
    
    
    private static void loopPrincipal() {
        while (true) {
            String[] opcoes = {
                "Ler Dicas da Taverna",
                "Escolher Item (Armorial)",
                "Ver Minha Mala",
                "Seguir para a Masmorra!"
            };

            int escolha = JOptionPane.showOptionDialog(
                null,
                "=== PREPARACAO PARA A JORNADA ===\n\n"
                + "Aventureiro: " + usuario.getNome() + "\n"
                + "Mala: " + mala.getQtdItens() + " / 5 itens\n"
                + "(Necessario levar no minimo 4 itens)\n\n"
                + "O que deseja fazer?",
                "Menu Principal",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                opcoes,
                opcoes[0]
            );

            if (escolha == JOptionPane.CLOSED_OPTION) {
                System.exit(0);
            }

            switch (escolha) {
                case 0: mostrarDicas(); break;
                case 1: escolherItem(); break;
                case 2: abrirMala(); break;
                case 3:
                    if (mala.getQtdItens() < 4) {
                        JOptionPane.showMessageDialog(null, "Voce precisa de pelo menos 4 itens para sobreviver a masmorra!", "Aviso", JOptionPane.WARNING_MESSAGE);
                    } else {
                        irParaMasmorra();
                        return;
                    }
                    break;
            }
        }
    }

    
    
    
    private static void mostrarDicas() {
        StringBuilder sb = new StringBuilder("=== DICAS OUVIDAS NA TAVERNA ===\n\n");
        for (String d : dicasDaTaverna) {
            sb.append(d).append("\n\n");
        }
        sb.append("Use essas informacoes para evitar as 2 Mas Escolhas!");

        JOptionPane.showMessageDialog(null, sb.toString(), "Dicas e Boatos", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void escolherItem() {
        if (mala.estaCheia()) {
            limiteUI.exibirMalaCheia();
            return;
        }

        List<Recurso> capturaiveis = new ArrayList<>();
        for (Recurso r : recursosDisponiveis) {
            if (mala.buscarRecurso(r.getNome()) == null) {
                capturaiveis.add(r);
            }
        }

        String[] opcoes = new String[capturaiveis.size()];
        for (int i = 0; i < capturaiveis.size(); i++) {
            opcoes[i] = capturaiveis.get(i).getNome();
        }

        String selecionado = (String) JOptionPane.showInputDialog(
            null,
            "Selecione o item para adicionar a mala:",
            "Armorial",
            JOptionPane.PLAIN_MESSAGE, null, opcoes, opcoes[0]
        );
        if (selecionado == null) return;

        String nomeEscolhido = selecionado.trim();
        Recurso escolhido = null;
        for (Recurso r : capturaiveis) {
            if (r.getNome().equals(nomeEscolhido)) escolhido = r;
        }

        if (escolhido != null) {
            usuarioUI.CapturaRecurso(usuario, mala, escolhido);
            JOptionPane.showMessageDialog(null, "Item '" + escolhido.getNome() + "' adicionado!\nMala: " + mala.getQtdItens() + "/5");
        }
    }

    private static void abrirMala() {
        if (mala.estaVazia()) {
            limiteUI.exibirMalaVazia();
            return;
        }

        String nome = malaUI.exibirMala(mala);
        if (nome != null) {
            int resp = JOptionPane.showConfirmDialog(null, "Deseja devolver o item '" + nome + "' para a prateleira?", "Gerenciar Mala", JOptionPane.YES_NO_OPTION);
            if (resp == JOptionPane.YES_OPTION) {
                deletarUI.DeletarRecursos(nome, mala.getQtdItens(), mala);
                JOptionPane.showMessageDialog(null, "Item devolvido.");
            }
        }
    }

    
    
    
    private static void irParaMasmorra() {
        StringBuilder narrativa = new StringBuilder("=== ADENTRANDO A MASMORRA ===\n\n");
        int itensBons = 0;
        int masEscolhas = 0;

        for (Recurso r : mala.getRecursos()) {
            narrativa.append("[").append(r.getNome()).append("] ");
            if (r.isRuim()) {
                narrativa.append("MA ESCOLHA!\n  -> ").append(r.getNaoUsado()).append("\n\n");
                masEscolhas++;
            } else {
                narrativa.append("BOA ESCOLHA!\n  -> ").append(r.getUsado()).append("\n\n");
                itensBons++;
            }
        }

        narrativa.append("==============================\n");
        narrativa.append("Total de itens levados: ").append(mala.getQtdItens()).append("\n");
        narrativa.append("Itens funcionando (Bons): ").append(itensBons).append("\n");
        narrativa.append("Falhas (Mas Escolhas): ").append(masEscolhas).append("\n\n");

        boolean vitoria = false;
        if (masEscolhas >= 2) {
            narrativa.append("DERROTA! Voce cometeu DUAS MAS ESCOLHAS.\nSeu equipamento falhou nos momentos criticos e os monstros o capturaram.");
        } else {
            narrativa.append("VITORIA! Voce sobreviveu aos perigos usando deducoes inteligentes\ne chegou ate o castelo com sucesso!");
            vitoria = true;
        }

        JOptionPane.showMessageDialog(
            null,
            narrativa.toString(),
            vitoria ? "RESULTADO: VITORIA" : "RESULTADO: DERROTA",
            vitoria ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE
        );

        System.exit(0);
    }
}
