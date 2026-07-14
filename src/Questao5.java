// Questão 5: Interface
// O arquivo deve se chamar Questao5.java
class Questao5 { // Removido o 'public'

    // 1. Define a interface Avaliado com um método abstrato (Questão 197)
    interface Avaliado {
        String avaliarDesempenho();
    }

    // 2. Classe Pessoa (mantida da Questão 3 para Herança)
    static class Pessoa {
        protected String nome;

        public Pessoa(String nome) {
            this.nome = nome;
        }
    }

    // 3. Classe Aluno implementa a interface Avaliado (Questão 198)
    static class Aluno extends Pessoa implements Avaliado {
        private String curso; // <-- CORRIGIDO: Ponto e vírgula adicionado aqui

        public Aluno(String nome, String curso) {
            super(nome);
            this.curso = curso;
        }

        // Implementação obrigatória do método da interface (Questão 198)
        @Override
        public String avaliarDesempenho() {
            return "Aluno " + nome + " obteve ótimo desempenho no curso de " + curso + "!";
        }
    }

    public static void main(String[] args) {

        // Criação do objeto Aluno (Questão 199)
        Aluno aluno = new Aluno("Wagner Sarafin Costa", "Sistemas para Internet");

        System.out.println("--- Questão 5: Interface ---");
        // Invoca o método da interface (Polimorfismo de Interface)
        System.out.println("Resultado da Avaliação: " + aluno.avaliarDesempenho());
    }
}