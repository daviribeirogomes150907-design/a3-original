import java.util.List;
import java.util.Scanner;

public class MenuEquipe {
    private EquipeDAO dao = new EquipeDAO();
    private MenuUsuario menuUsuario;
    private Scanner sc;

    public MenuEquipe(MenuUsuario menuUsuario, Scanner sc) {
        this.menuUsuario = menuUsuario;
        this.sc = sc;
    }

    public void exibir() {
        int opcao;
        do {
            System.out.println("\n=== EQUIPES ===");
            System.out.println("1. Cadastrar equipe");
            System.out.println("2. Listar equipes");
            System.out.println("3. Adicionar membro à equipe");
            System.out.println("4. Remover membro da equipe");
            System.out.println("5. Editar equipe");
            System.out.println("6. Remover equipe");
            System.out.println("0. Voltar");
            System.out.print("Opção: ");
            opcao = Integer.parseInt(sc.nextLine());

            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> listar();
                case 3 -> adicionarMembro();
                case 4 -> removerMembro();
                case 5 -> editar();
                case 6 -> remover();
                case 0 -> System.out.println("Voltando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void cadastrar() {
        System.out.println("\n-- Cadastrar Equipe --");
        System.out.print("Nome da equipe: ");
        String nome = sc.nextLine();
        System.out.print("Descrição: ");
        String desc = sc.nextLine();
        dao.inserir(new Equipe(nome, desc));
        System.out.println("Equipe cadastrada com sucesso!");
    }

    public void listar() {
        List<Equipe> lista = dao.listarTodos();
        if (lista.isEmpty()) { System.out.println("Nenhuma equipe cadastrada."); return; }
        System.out.println("\n-- Lista de Equipes --");
        for (Equipe e : lista) {
            System.out.println(e);
            if (!e.getMembros().isEmpty()) {
                System.out.println("  Membros:");
                e.getMembros().forEach(m -> System.out.println("    - [" + m.getId() + "] " + m.getNomeCompleto()));
            }
        }
    }

    private void adicionarMembro() {
        listar();
        System.out.print("ID da equipe: ");
        int idEquipe = Integer.parseInt(sc.nextLine());
        menuUsuario.listar();
        System.out.print("ID do usuário a adicionar: ");
        int idUsuario = Integer.parseInt(sc.nextLine());
        dao.adicionarMembro(idEquipe, idUsuario);
        System.out.println("Membro adicionado!");
    }

    private void removerMembro() {
        listar();
        System.out.print("ID da equipe: ");
        int idEquipe = Integer.parseInt(sc.nextLine());
        System.out.print("ID do usuário a remover: ");
        int idUsuario = Integer.parseInt(sc.nextLine());
        dao.removerMembro(idEquipe, idUsuario);
        System.out.println("Membro removido.");
    }

    private void editar() {
        listar();
        System.out.print("ID da equipe a editar: ");
        int id = Integer.parseInt(sc.nextLine());
        Equipe e = dao.buscarPorId(id);
        if (e == null) { System.out.println("Equipe não encontrada."); return; }

        System.out.print("Novo nome (Enter para manter): ");
        String v = sc.nextLine();
        if (!v.isBlank()) e.setNome(v);

        System.out.print("Nova descrição (Enter para manter): ");
        v = sc.nextLine();
        if (!v.isBlank()) e.setDescricao(v);

        dao.atualizar(e);
        System.out.println("Equipe atualizada!");
    }

    private void remover() {
        listar();
        System.out.print("ID da equipe a remover: ");
        int id = Integer.parseInt(sc.nextLine());
        dao.remover(id);
        System.out.println("Equipe removida.");
    }

    public Equipe buscarPorId(int id) { return dao.buscarPorId(id); }
    public List<Equipe> listarTodos() { return dao.listarTodos(); }
}
