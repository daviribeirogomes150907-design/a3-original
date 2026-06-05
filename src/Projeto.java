public class Projeto {
    private int id;
    private String nome;
    private String descricao;
    private String dataInicio;
    private String dataTerminoPrevista;
    private StatusProjeto status;
    private Usuario gerente;

    public Projeto(String nome, String descricao, String dataInicio,
                   String dataTerminoPrevista, StatusProjeto status, Usuario gerente) {
        this.id = 0;
        this.nome = nome;
        this.descricao = descricao;
        this.dataInicio = dataInicio;
        this.dataTerminoPrevista = dataTerminoPrevista;
        this.status = status;
        this.gerente = gerente;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public String getDataInicio() { return dataInicio; }
    public String getDataTerminoPrevista() { return dataTerminoPrevista; }
    public StatusProjeto getStatus() { return status; }
    public Usuario getGerente() { return gerente; }

    public void setNome(String nome) { this.nome = nome; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setDataTerminoPrevista(String data) { this.dataTerminoPrevista = data; }
    public void setStatus(StatusProjeto status) { this.status = status; }
    public void setGerente(Usuario gerente) { this.gerente = gerente; }

    @Override
    public String toString() {
        return String.format("[%d] %s | Início: %s | Término: %s | Status: %s | Gerente: %s",
                id, nome, dataInicio, dataTerminoPrevista, status, gerente.getNomeCompleto());
    }
}
