public class Usuario {
    private int id;
    private String nomeCompleto;
    private String cpf;
    private String email;
    private String cargo;
    private String login;
    private String senha;
    private PerfilUsuario perfil;

    public Usuario(String nomeCompleto, String cpf, String email, String cargo,
                   String login, String senha, PerfilUsuario perfil) {
        this.id = 0;
        this.nomeCompleto = nomeCompleto;
        this.cpf = cpf;
        this.email = email;
        this.cargo = cargo;
        this.login = login;
        this.senha = senha;
        this.perfil = perfil;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNomeCompleto() { return nomeCompleto; }
    public String getCpf() { return cpf; }
    public String getEmail() { return email; }
    public String getCargo() { return cargo; }
    public String getLogin() { return login; }
    public String getSenha() { return senha; }
    public PerfilUsuario getPerfil() { return perfil; }

    public void setNomeCompleto(String nomeCompleto) { this.nomeCompleto = nomeCompleto; }
    public void setEmail(String email) { this.email = email; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public void setSenha(String senha) { this.senha = senha; }
    public void setPerfil(PerfilUsuario perfil) { this.perfil = perfil; }

    @Override
    public String toString() {
        return String.format("[%d] %s | CPF: %s | Email: %s | Cargo: %s | Login: %s | Perfil: %s",
                id, nomeCompleto, cpf, email, cargo, login, perfil);
    }
}
