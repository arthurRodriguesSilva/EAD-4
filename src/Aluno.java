public class Aluno {
    private String nome;
    private int idade;
    private String curso;
    private boolean matriculado;
    private double nota1;
    private double nota2;

    public Aluno(String nome, int idade, String curso) {
        this.nome = nome;
        this.idade = idade;
        this.curso = curso;
        this.matriculado = false;
        this.nota1 = 0.0;
        this.nota2 = 0.0;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public void matricular() {
        if (matriculado == false) {
            matriculado = true;
            System.out.println("Aluno matriculado com sucesso.");
        } else {
            System.out.println("Aluno já matriculado.");
        }
    }

    public void cancelarMatricula() {
        if (matriculado == true) {
            matriculado = false;
            System.out.println("Matricula cancelada.");
        } else {
            System.out.println("Aluno já está com a matrícula inativa.");
        }
    }

    public boolean verificarMaioridade() {
        if (idade >= 18) {
            System.out.println("Aluno é maior de idade e pode participar dos cursos noturnos.");
            return true;
        } else {
            System.out.println("Aluno é menor de idade.");
            return false;
        }
    }

    public void cadastrarNotas(double n1, double n2) {
        this.nota1 = n1;
        this.nota2 = n2;
        System.out.println("Notas cadastradas com sucesso!");
    }

    public double calcularMedia() {
        if (this.nota1 == 0.0 && this.nota2 == 0.0) {
            System.out.println("Notas ainda não cadastradas.");
            return 0;
        } else {
            double media = ((this.nota1 + this.nota2) / 2);
            return media;
        }
    }

    public void verificarAprovacao(){
        double media = calcularMedia();
        if (media >= 6.0){
            System.out.println("Aluno aprovado(a)!");
        }else if (media < 6.0){
            System.out.println("Reprovado.");
        }else{
            System.out.println("Notas não cadastradas.");
        }
    }

    public void exibirInformacoes(){
        System.out.println("===INFORMAÇÕES DO ALUNO===");
        System.out.println("Nome: " + this.nome);
        System.out.println("Idade: " + this.idade);
        System.out.println("Curso: " + this.curso);
        if (matriculado == true) {
            System.out.println("Aluno(a) matriculado!");
        }else{
            System.out.println("Aluno(a) não matriculado.");
        }
        System.out.println("Nota 1: " + this.nota1 + " Nota 2: " + this.nota2);
        System.out.println("Média: " +calcularMedia());
    }

}
