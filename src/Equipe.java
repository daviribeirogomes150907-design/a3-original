import java.util.ArrayList;
import java.util.List;

public class Equipe {
    private int id;
    private String nome;
    private String descricao;
    private List<Usuario> membros;

    public Equipe(String nome, String descricao) {
        this.id = 0;
        this.nome = nome;
        this.descricao = descricao;
        this.membros = new ArrayList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public List<Usuario> getMembros() { return membros; }

    public void setNome(String nome) { this.nome = nome; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public void adicionarMembro(Usuario u) {
        if (membros.stream().noneMatch(m -> m.getId() == u.getId())) {
            membros.add(u);
        }
    }

    public void removerMembro(int usuarioId) {
        membros.removeIf(m -> m.getId() == usuarioId);
    }

    @Override
    public String toString() {
        return String.format("[%d] %s | Descrição: %s | Membros: %d",
                id, nome, descricao, membros.size());
    }
}
