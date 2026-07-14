/// Questão 3: Herança
// O arquivo deve se chamar Questao3.java
class Questao3 { // Removido o 'public' para evitar o erro do IDE

    // 1. Classe Pessoa (Superclasse) com o atributo nome (Questão 43)
    static class Pessoa {
        protected String nome; // 'protected' permite que as subclasses herdem

        public Pessoa(String nome) {
            this.nome = nome;
        }

        public String getNome() { // Método getter para nome
            return nome;
        }
    }

    // 2. Classe Aluno herda de Pessoa e adiciona curso (Questão 44)
    static class Aluno extends Pessoa {
        private String curso;

        public Aluno(String nome, String curso) {
            super(nome); // Chama o construtor da classe-mãe (Pessoa)
            this.curso = curso;
        }

        public String getCurso() { // Getter para curso
            return curso;
        }
    }

    // 3. Classe Professor herda de Pessoa e adiciona disciplina (Questão 45)
    static class Professor extends Pessoa {
        private String disciplina;

        public Professor(String nome, String disciplina) {
            super(nome); // Chama o construtor da classe-mãe (Pessoa)
            this.disciplina = disciplina;
        }

        public String getDisciplina() { // Getter para disciplina
            return disciplina;
        }
    }

    public static void main(String[] args) {

        // Criação de objetos: Aluno com seus dados (Questão 47)
        Aluno aluno = new Aluno("Wagner Sarafin Costa", "Sistemas para Internet");
        // Criação de objetos: Professor com dados fictícios (Questão 48)
        Professor professor = new Professor("Edmar Sene" + "", "Programação Orientada a Objetos");

        System.out.println("--- Questão 3: Herança ---");

        // Exibe todos os atributos do Aluno (Questão 49)
        System.out.println("=== DADOS DO ALUNO ===");
        System.out.println("Nome (herdado de Pessoa): " + aluno.getNome());
        System.out.println("Curso (próprio de Aluno): " + aluno.getCurso());

        // Exibe todos os atributos do Professor (Questão 49)
        System.out.println("\n=== DADOS DO PROFESSOR ===");
        System.out.println("Nome (herdado de Pessoa): " + professor.getNome());
        System.out.println("Disciplina (própria de Professor): " + professor.getDisciplina());
    }
}