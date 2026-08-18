import java.util.ArrayList;
import java.util.List;

public class Aluno {
    private List<Disciplina> disciplinas;
    
    public Aluno() {
        this.disciplinas = new ArrayList<>();
    }
    
    public void adicionarDisciplina(Disciplina disciplina) {
        disciplinas.add(disciplina);
    }

    // Método para ver todos os resultados de disciplinas
    public void exibirResultados() {
        for (int i = 0; i < disciplinas.size(); i++) {
            String status = disciplinas.get(i).getResultado() ? "APROVADO" : "REPROVADO";
            System.out.println("Disciplina " + (i+1) + ": " + status);
        }
    }
}
