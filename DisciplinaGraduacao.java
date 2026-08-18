public class DisciplinaGraduacao extends Disciplina {
   private double[] notas;
    
    // Construtor que aceita múltiplas notas
    public DisciplinaGraduacao(double... notas) {
        this.notas = notas;
    }
    
    @Override
    public boolean getResultado() {
        if (notas.length == 0) return false;
        return calcularMedia() >= 7;
    }
    
    private double calcularMedia() {
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma / notas.length;
    }    
}
