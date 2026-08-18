public class DisciplinaEspecializacao extends Disciplina {
    private char conceito;

    public DisciplinaEspecializacao(char conceito){
        this.conceito = conceito;
    }

    @Override
    public boolean getResultado() {
        return conceito != 'D';
    }
}
