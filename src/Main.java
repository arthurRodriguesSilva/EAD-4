public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Thauany", 16, "Direito");

        aluno1.exibirInformacoes();

        aluno1.matricular();

        aluno1.cadastrarNotas(9.2, 8.9);

        aluno1.exibirInformacoes();

        aluno1.verificarAprovacao();
    }
}