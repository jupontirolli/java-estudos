public class Chamado {
    private int codigo;
    private String titulo;
    private Prioridade prioridade;
    private Usuario solicitante;

    public Chamado(int codigo, String titulo, Prioridade prioridade, Usuario solicitante) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.prioridade = prioridade;
        this.solicitante = solicitante;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade;
    }

    public Usuario getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(Usuario solicitante) {
        this.solicitante = solicitante;
    }

    @Override
    public String toString() {
        return "Chamado{" +
                "codigo=" + codigo +
                ", titulo='" + titulo + '\'' +
                ", prioridade=" + prioridade +
                ", solicitante=" + solicitante +
                '}';
    }
}
