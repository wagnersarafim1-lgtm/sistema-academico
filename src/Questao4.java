// Questão 4: Polimorfismo
// O arquivo deve se chamar Questao4.java
class Questao4 { // Removido o 'public'

    // Classe Pessoa (Superclasse) com o método apresentar()
    static class Pessoa {
        protected String nome;

        public Pessoa(String nome) {
            this.nome = nome;
        }

        // Método base (Questão 51)
        public String apresentar() {
            return "Olá, meu nome é " + nome + ".";
        }
    } // <--- CHAVE DE FECHAMENTO CORRETA

    // Classe Aluno herda de Pessoa e sobrescreve apresentar()
    static class Aluno extends Pessoa {
        private String curso;

        public Aluno(String nome, String curso) {
            super(nome);
            this.curso = curso;
        }

        // Sobrescrita do método para Polimorfismo (Questão 52)
        @Override
        public String apresentar() {
            return "Sou o aluno " + nome + " do curso de " + curso + ".";
        }
    } // <--- CHAVE DE FECHAMENTO CORRETA

    // Classe Professor herda de Pessoa e sobrescreve apresentar()
    static class Professor extends Pessoa {
        private String disciplina;

        public Professor(String nome, String disciplina) {
            super(nome);
            this.disciplina = disciplina;
        }

        // Sobrescrita do método para Polimorfismo (Questão 52)
        @Override
        public String apresentar() {
            return "Sou o professor " + nome + " da disciplina de " + disciplina + ".";
        }
    } // <--- CHAVE DE FECHAMENTO CORRETA

    public static void main(String[] args) {

        // Criação de objetos Aluno e Professor
        Aluno aluno = new Aluno("Wagner Sarafin Costa", "Sistemas para Internet");
        Professor professor = new Professor("Edmar Sene", "POO");

        // Demonstração do Polimorfismo (Questão 53)
        // O mesmo método 'apresentar()' tem comportamentos diferentes
        System.out.println("--- Questão 4: Polimorfismo ---");
        System.out.println("Apresentação do Aluno: " + aluno.apresentar());
        System.out.println("Apresentação do Professor: " + professor.apresentar());
    }
} // <--- CHAVE DE FECHAMENTO FINAL
