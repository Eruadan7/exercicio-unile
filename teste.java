public class teste {
    public static void main(String[] args){
        // Criando aluno
        Aluno aluno = new Aluno();

        // Criando disciplinas
        Disciplina matematica = new DisciplinaGraduacao(8.5, 7.0);
        Disciplina portugues = new DisciplinaGraduacao(6.0, 5.5);
        Disciplina sociologia = new DisciplinaEspecializacao('D');

        // Adicionando ao aluno
        aluno.adicionarDisciplina(matematica);
        aluno.adicionarDisciplina(portugues);
        aluno.adicionarDisciplina(sociologia);

        // ver resultados
        aluno.exibirResultados();

    }
}
