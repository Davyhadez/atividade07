package exercicios.atv6;

public class Turma {
    private String codigo;
    private Professor professor;

    public Turma(String codigo) {
        this.codigo = codigo;
        this.professor = null;
    }

     public void setProfessor(Professor p) {
        this.professor = p;
        System.out.println("Professor(a) " + p.getNome() + " associado(a) à turma " + this.codigo);

    }
     public void resumo() {
        System.out.println("\n--- Resumo da Turma ---");
        System.out.println("Código da Turma: " + this.codigo);

        if (this.professor != null) {
            System.out.println("Professor(a): " + this.professor.getNome());
        } else {
            System.out.println("Professor(a): Não atribuído(a)");
        }
        System.out.println("------------------------\n");
    }
}
