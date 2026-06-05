public class Alocacao {
    private int id;
    private Equipe equipe;
    private Projeto projeto;

    public Alocacao(Equipe equipe, Projeto projeto) {
        this.id = 0;
        this.equipe = equipe;
        this.projeto = projeto;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Equipe getEquipe() { return equipe; }
    public Projeto getProjeto() { return projeto; }

    @Override
    public String toString() {
        return String.format("[%d] Equipe: %s → Projeto: %s", id, equipe.getNome(), projeto.getNome());
    }
}
