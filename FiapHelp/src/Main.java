public class Main {
    public static void main(String[] args) {

        Setor setor = new Setor("Secretaria", 2, "2045");
        Usuario usuario = new Usuario("Marina Souza", "marina@escola.com", 1001, setor);
        Chamado chamado = new Chamado(1, "Impressora não imprime", Prioridade.MEDIA, usuario);
        System.out.println(chamado);

        chamado.setPrioridade(Prioridade.URGENTE); //set pra alterar o valor
        System.out.println(chamado.getPrioridade());

        System.out.println(chamado.getSolicitante().getSetor().getRamal());





    }
}