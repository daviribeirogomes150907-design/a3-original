import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        MenuUsuario menuUsuario = new MenuUsuario(sc);
        MenuProjeto menuProjeto = new MenuProjeto(menuUsuario, sc);
        MenuEquipe menuEquipe = new MenuEquipe(menuUsuario, sc);
        MenuAlocacao menuAlocacao = new MenuAlocacao(menuEquipe, menuProjeto, sc);
        Relatorios relatorios = new Relatorios(sc);

        int opcao;
        do {
            System.out.println("\n╔══════════════════════════════════╗");
            System.out.println("║  SISTEMA DE GESTÃO DE PROJETOS   ║");
            System.out.println("╚══════════════════════════════════╝");
            System.out.println("1. Usuários");
            System.out.println("2. Projetos");
            System.out.println("3. Equipes");
            System.out.println("4. Alocar Equipes em Projetos");
            System.out.println("5. Relatórios");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            opcao = Integer.parseInt(sc.nextLine());

            switch (opcao) {
                case 1 -> menuUsuario.exibir();
                case 2 -> menuProjeto.exibir();
                case 3 -> menuEquipe.exibir();
                case 4 -> menuAlocacao.exibir();
                case 5 -> relatorios.exibir();
                case 0 -> System.out.println("Saindo do sistema. Até logo!");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        sc.close();
    }
}
