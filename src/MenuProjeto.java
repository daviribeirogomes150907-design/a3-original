import java.util.List;
import java.util.Scanner;

public class MenuProjeto {
    private ProjetoDAO dao = new ProjetoDAO();
    private MenuUsuario menuUsuario;
    private Scanner sc;

    public MenuProjeto(MenuUsuario menuUsuario, Scanner sc) {
        this.menuUsuario = menuUsuario;
        this.sc = sc;
    }

    public void exibir() {
        int opcao;
        do {
            System.out.println("\n=== PROJETOS ===");
            System.out.println("1. Cadastrar projeto");
            System.out.println("2. Listar projetos");
            System.out.println("3. Editar projeto");
            System.out.println("4. Remover projeto");
            System.out.println("0. Voltar");
            System.out.print("Opção: ");
            opcao = Integer.parseInt(sc.nextLine());

            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> listar();
                case 3 -> editar();
                case 4 -> remover();
                case 0 -> System.out.println("Voltando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void cadastrar() {
        System.out.println("\n-- Cadastrar Projeto --");
        System.out.print("Nome do projeto: ");
        String nome = sc.nextLine();
        System.out.print("Descrição: ");
        String desc = sc.nextLine();
        System.out.print("Data de início (dd/mm/aaaa): ");
        String inicio = sc.nextLine();
        System.out.print("Data de término prevista (dd/mm/aaaa): ");
        String termino = sc.nextLine();
        System.out.println("Status: 1-Planejado  2-Em Andamento  3-Concluído  4-Cancelado");
        System.out.print("Escolha: ");
        int s = Integer.parseInt(sc.nextLine());
        StatusProjeto status = switch (s) {
            case 2 -> StatusProjeto.EM_ANDAMENTO;
            case 3 -> StatusProjeto.CONCLUIDO;
            case 4 -> StatusProjeto.CANCELADO;
            default -> StatusProjeto.PLANEJADO;
        };

        menuUsuario.listarGerentes();
        System.out.print("ID do gerente responsável: ");
        int idGerente = Integer.parseInt(sc.nextLine());
        Usuario gerente = menuUsuario.buscarPorId(idGerente);
        if (gerente == null) { System.out.println("Gerente não encontrado."); return; }

        dao.inserir(new Projeto(nome, desc, inicio, termino, status, gerente));
        System.out.println("Projeto cadastrado com sucesso!");
    }

    public void listar() {
        List<Projeto> lista = dao.listarTodos();
        if (lista.isEmpty()) { System.out.println("Nenhum projeto cadastrado."); return; }
        System.out.println("\n-- Lista de Projetos --");
        lista.forEach(System.out::println);
    }

    private void editar() {
        listar();
        System.out.print("ID do projeto a editar: ");
        int id = Integer.parseInt(sc.nextLine());
        Projeto p = dao.buscarPorId(id);
        if (p == null) { System.out.println("Projeto não encontrado."); return; }

        System.out.print("Novo nome (Enter para manter): ");
        String v = sc.nextLine();
        if (!v.isBlank()) p.setNome(v);

        System.out.print("Nova descrição (Enter para manter): ");
        v = sc.nextLine();
        if (!v.isBlank()) p.setDescricao(v);

        System.out.print("Nova data de término (Enter para manter): ");
        v = sc.nextLine();
        if (!v.isBlank()) p.setDataTerminoPrevista(v);

        System.out.println("Novo status (0=manter  1=Planejado  2=Em Andamento  3=Concluído  4=Cancelado):");
        System.out.print("Escolha: ");
        int s = Integer.parseInt(sc.nextLine());
        if (s > 0) p.setStatus(switch (s) {
            case 2 -> StatusProjeto.EM_ANDAMENTO;
            case 3 -> StatusProjeto.CONCLUIDO;
            case 4 -> StatusProjeto.CANCELADO;
            default -> StatusProjeto.PLANEJADO;
        });

        dao.atualizar(p);
        System.out.println("Projeto atualizado!");
    }

    private void remover() {
        listar();
        System.out.print("ID do projeto a remover: ");
        int id = Integer.parseInt(sc.nextLine());
        dao.remover(id);
        System.out.println("Projeto removido.");
    }

    public Projeto buscarPorId(int id) { return dao.buscarPorId(id); }
    public List<Projeto> listarTodos() { return dao.listarTodos(); }
}
