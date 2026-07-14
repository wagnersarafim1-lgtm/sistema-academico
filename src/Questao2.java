// Questão 2: Encapsulamento [cite: 38]
public class Questao2 {

    static class Aluno {
        private String nome; // Atributo privado [cite: 39]
        private String matricula; // Atributo privado [cite: 39]

        // Construtor
        public Aluno(String nome, String matricula) {
            this.nome = nome;
            this.matricula = matricula;
        }

        // Getter para nome [cite: 40]
        public String getNome() {
            return nome;
        }

        // Setter para nome (permite alteração) [cite: 40]
        public void setNome(String nome) {
            this.nome = nome;
        }

        // Getter para matrícula [cite: 40]
        public String getMatricula() {
            return matricula;
        }

        // Setter para matrícula [cite: 40]
        public void setMatricula(String matricula) {
            this.matricula = matricula;
        }
    }

    public static void main(String[] args) {
        // Cria o objeto usando o construtor
        Aluno aluno1 = new Aluno("Wagner Sarafin Costa", "222048644-5");

        System.out.println("--- Questão 2: Encapsulamento ---");
        System.out.println("Nome Inicial: " + aluno1.getNome());

        // Altera o nome usando o setter (demonstra encapsulamento) [cite: 41]
        aluno1.setNome("Wagner S. Costa (Atualizado)");

        // Exibe o novo nome usando o getter [cite: 41]
        System.out.println("Nome Alterado (via setter/getter): " + aluno1.getNome());
    }
}