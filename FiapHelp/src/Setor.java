public class Setor {
    private String nome;
    private int andar;
    private String ramal;

    public Setor(String nome, int andar, String ramal) {
        this.nome = nome;
        this.andar = andar;
        this.ramal = ramal;
    }

    public Setor() {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getAndar() {
        return andar;
    }

    public void setAndar(int andar) {
        this.andar = andar;
    }

    public String getRamal() {
        return ramal;
    }

    public void setRamal(String ramal) {
        this.ramal = ramal;
    }

    @Override
    public String toString() {
        return "Setor{" +
                "nome='" + nome + '\'' +
                ", andar=" + andar +
                ", ramal='" + ramal + '\'' +
                '}';
    }
}

