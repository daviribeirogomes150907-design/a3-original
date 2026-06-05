import java.util.List;
import java.util.Scanner;

public class MenuAlocacao {
    private AlocacaoDAO dao = new AlocacaoDAO();
    private MenuEquipe menuEquipe;
    private MenuProjeto menuProjeto;
    private Scanner sc;

    public MenuAlocacao(MenuEquipe menuEquipe, MenuProjeto menuProjeto, Scanner sc) {
        this.menuEquipe = menuEquipe;
        this.menuProjeto = menuProjeto;
        this.sc = sc;
    }

    public void exibir() {
        int opcao;
        do {
            System.out.println("\n=== ALOCAÇÃO DE EQUIPES ===");
            System.out.println("1. Alocar equipe em projeto");
            System.out.println("2. Listar alocações");
            System.out.println("3. Remover alocação");
            System.out.println("0. Voltar");
            System.out.print("Opção: ");
            opcao = Integer.parseInt(sc.nextLine());

            switch (opcao) {
                case 1 -> alocar();
                case 2 -> listar();
                case 3 -> remover();
                case 0 -> System.out.println("Voltando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void alocar() {
        menuEquipe.listar();
        System.out.print("ID da equipe: ");
        int idEquipe = Integer.parseInt(sc.nextLine());
        Equipe equipe = menuEquipe.buscarPorId(idEquipe);
        if (equipe == null) { System.out.println("Equipe não encontrada."); return; }

        menuProjeto.listar();
        System.out.print("ID do projeto: ");
        int idProjeto = Integer.parseInt(sc.nextLine());
        Projeto projeto = menuProjeto.buscarPorId(idProjeto);
        if (projeto == null) { System.out.println("Projeto não encontrado."); return; }

        if (dao.jaExiste(idEquipe, idProjeto)) {
            System.out.println("Essa equipe já está alocada nesse projeto.");
            return;
        }

        dao.inserir(new Alocacao(equipe, projeto));
        System.out.println("Equipe alocada com sucesso!");
    }

    private void listar() {
        List<Alocacao> lista = dao.listarTodos();
        if (lista.isEmpty()) { System.out.println("Nenhuma alocação registrada."); return; }
        System.out.println("\n-- Alocações --");
        lista.forEach(System.out::println);
    }

    private void remover() {
        listar();
        System.out.print("ID da alocação a remover: ");
        int id = Integer.parseInt(sc.nextLine());
        dao.remover(id);
        System.out.println("Alocação removida.");
    }

    public List<Alocacao> listarTodos() { return dao.listarTodos(); }
}
