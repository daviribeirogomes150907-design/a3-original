import java.util.List;
import java.util.Scanner;

public class Relatorios {
    private ProjetoDAO projetoDAO = new ProjetoDAO();
    private EquipeDAO equipeDAO = new EquipeDAO();
    private AlocacaoDAO alocacaoDAO = new AlocacaoDAO();
    private Scanner sc;

    public Relatorios(Scanner sc) {
        this.sc = sc;
    }

    public void exibir() {
        int opcao;
        do {
            System.out.println("\n=== RELATÓRIOS ===");
            System.out.println("1. Projetos por status");
            System.out.println("2. Equipes alocadas em um projeto");
            System.out.println("3. Projetos de uma equipe");
            System.out.println("0. Voltar");
            System.out.print("Opção: ");
            opcao = Integer.parseInt(sc.nextLine());

            switch (opcao) {
                case 1 -> relatorioPorStatus();
                case 2 -> equipesNoProjeto();
                case 3 -> projetosDaEquipe();
                case 0 -> System.out.println("Voltando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void relatorioPorStatus() {
        System.out.println("Filtrar: 1-Planejado  2-Em Andamento  3-Concluído  4-Cancelado  0-Todos");
        System.out.print("Escolha: ");
        int s = Integer.parseInt(sc.nextLine());
        List<Alocacao> alocacoes = alocacaoDAO.listarTodos();

        System.out.println("\n-- Relatório de Projetos --");
        projetoDAO.listarTodos().stream()
            .filter(p -> s == 0 || p.getStatus().ordinal() == s - 1)
            .forEach(p -> {
                System.out.println(p);
                long qtd = alocacoes.stream().filter(a -> a.getProjeto().getId() == p.getId()).count();
                System.out.println("  Equipes alocadas: " + qtd);
            });
    }

    private void equipesNoProjeto() {
        List<Projeto> projetos = projetoDAO.listarTodos();
        if (projetos.isEmpty()) { System.out.println("Nenhum projeto cadastrado."); return; }
        projetos.forEach(p -> System.out.println("[" + p.getId() + "] " + p.getNome()));
        System.out.print("ID do projeto: ");
        int id = Integer.parseInt(sc.nextLine());
        Projeto projeto = projetoDAO.buscarPorId(id);
        if (projeto == null) { System.out.println("Projeto não encontrado."); return; }

        System.out.println("\nEquipes no projeto '" + projeto.getNome() + "':");
        List<Alocacao> found = alocacaoDAO.listarTodos().stream()
            .filter(a -> a.getProjeto().getId() == id).toList();

        if (found.isEmpty()) {
            System.out.println("  Nenhuma equipe alocada.");
        } else {
            found.forEach(a -> {
                System.out.println("  > " + a.getEquipe().getNome());
                a.getEquipe().getMembros().forEach(m ->
                    System.out.println("      - " + m.getNomeCompleto() + " (" + m.getCargo() + ")"));
            });
        }
    }

    private void projetosDaEquipe() {
        List<Equipe> equipes = equipeDAO.listarTodos();
        if (equipes.isEmpty()) { System.out.println("Nenhuma equipe cadastrada."); return; }
        equipes.forEach(e -> System.out.println("[" + e.getId() + "] " + e.getNome()));
        System.out.print("ID da equipe: ");
        int id = Integer.parseInt(sc.nextLine());
        Equipe equipe = equipeDAO.buscarPorId(id);
        if (equipe == null) { System.out.println("Equipe não encontrada."); return; }

        System.out.println("\nProjetos da equipe '" + equipe.getNome() + "':");
        List<Alocacao> found = alocacaoDAO.listarTodos().stream()
            .filter(a -> a.getEquipe().getId() == id).toList();

        if (found.isEmpty()) {
            System.out.println("  Equipe não alocada em nenhum projeto.");
        } else {
            found.forEach(a -> System.out.println("  > " + a.getProjeto()));
        }
    }
}
