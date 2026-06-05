import java.util.List;
import java.util.Scanner;

public class MenuUsuario {
    private UsuarioDAO dao = new UsuarioDAO();
    private Scanner sc;

    public MenuUsuario(Scanner sc) {
        this.sc = sc;
    }

    public void exibir() {
        int opcao;
        do {
            System.out.println("\n=== USUÁRIOS ===");
            System.out.println("1. Cadastrar usuário");
            System.out.println("2. Listar usuários");
            System.out.println("3. Editar usuário");
            System.out.println("4. Remover usuário");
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
        System.out.println("\n-- Cadastrar Usuário --");
        System.out.print("Nome completo: ");
        String nome = sc.nextLine();
        System.out.print("CPF: ");
        String cpf = sc.nextLine();
        System.out.print("E-mail: ");
        String email = sc.nextLine();
        System.out.print("Cargo: ");
        String cargo = sc.nextLine();
        System.out.print("Login: ");
        String login = sc.nextLine();
        System.out.print("Senha: ");
        String senha = sc.nextLine();
        System.out.println("Perfil: 1-Administrador  2-Gerente  3-Colaborador");
        System.out.print("Escolha: ");
        int p = Integer.parseInt(sc.nextLine());
        PerfilUsuario perfil = switch (p) {
            case 1 -> PerfilUsuario.ADMINISTRADOR;
            case 2 -> PerfilUsuario.GERENTE;
            default -> PerfilUsuario.COLABORADOR;
        };

        dao.inserir(new Usuario(nome, cpf, email, cargo, login, senha, perfil));
        System.out.println("Usuário cadastrado com sucesso!");
    }

    public void listar() {
        List<Usuario> lista = dao.listarTodos();
        if (lista.isEmpty()) { System.out.println("Nenhum usuário cadastrado."); return; }
        System.out.println("\n-- Lista de Usuários --");
        lista.forEach(System.out::println);
    }

    public void listarGerentes() {
        System.out.println("\n-- Usuários disponíveis como gerente --");
        dao.listarTodos().stream()
            .filter(u -> u.getPerfil() == PerfilUsuario.GERENTE || u.getPerfil() == PerfilUsuario.ADMINISTRADOR)
            .forEach(u -> System.out.println("[" + u.getId() + "] " + u.getNomeCompleto() + " (" + u.getPerfil() + ")"));
    }

    private void editar() {
        listar();
        System.out.print("ID do usuário a editar: ");
        int id = Integer.parseInt(sc.nextLine());
        Usuario u = dao.buscarPorId(id);
        if (u == null) { System.out.println("Usuário não encontrado."); return; }

        System.out.print("Novo nome (Enter para manter): ");
        String v = sc.nextLine();
        if (!v.isBlank()) u.setNomeCompleto(v);

        System.out.print("Novo e-mail (Enter para manter): ");
        v = sc.nextLine();
        if (!v.isBlank()) u.setEmail(v);

        System.out.print("Novo cargo (Enter para manter): ");
        v = sc.nextLine();
        if (!v.isBlank()) u.setCargo(v);

        System.out.println("Novo perfil (0=manter  1=Administrador  2=Gerente  3=Colaborador):");
        System.out.print("Escolha: ");
        int p = Integer.parseInt(sc.nextLine());
        if (p > 0) u.setPerfil(switch (p) {
            case 1 -> PerfilUsuario.ADMINISTRADOR;
            case 2 -> PerfilUsuario.GERENTE;
            default -> PerfilUsuario.COLABORADOR;
        });

        dao.atualizar(u);
        System.out.println("Usuário atualizado!");
    }

    private void remover() {
        listar();
        System.out.print("ID do usuário a remover: ");
        int id = Integer.parseInt(sc.nextLine());
        dao.remover(id);
        System.out.println("Usuário removido.");
    }

    public Usuario buscarPorId(int id) {
        return dao.buscarPorId(id);
    }
}
