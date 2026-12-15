public class Usuario {

    private String nome;
    private String email;
    private final int matricula;
    private Setor setor;

    public Usuario(String nome, String email, int matricula) {
        this.nome = nome;
        this.email = email;
        this.matricula = matricula;
    }

    public Usuario(String nome, String email, int matricula, Setor setor) {
        this.nome = nome;
        this.email = email;
        this.matricula = matricula;
        this.setor = setor;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public int getMatricula() {
        return matricula;
    }

    public Setor getSetor() {
        return setor;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSetor(Setor setor) {
        this.setor = setor;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                ", matricula=" + matricula +
                ", setor=" + setor +
                '}';
    }
}
