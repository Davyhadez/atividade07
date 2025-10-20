package exercicios.atv6;

public class Main {
    public static void main(String[] args) {
        Professor prof1 = new Professor("Prof. Diego");
        Turma turmaA = new Turma("POO-2025-B");

        turmaA.setProfessor(prof1);
        turmaA.resumo();

        Professor prof2 = new Professor("Prof. Samara");
        
        System.out.println("--- Trocando o professor(a) ---");
        turmaA.setProfessor(prof2);

        turmaA.resumo();
    }
}

