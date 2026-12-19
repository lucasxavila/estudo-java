package Fluxos.EstruturasDeRepeticao.For;

/*
    # Com for
    public class ExemploFor2 {
        public static void main(String[] args) {
            String alunos[] = { "FELIPE", "LUCAS", "JULIA", "MARIA" };

            for(int x = 0; x < alunos.length; x++) {
                System.out.println("O aluno no índice x= " + x + " é " + alunos);
            }
        }
    }
*/

// Com for-each
// for-each: Repete uma vez para cada item de uma lista.

// Estrutura: for(declaração da variável temporária : coleção ou array) {}

public class ExemploForEach {
    public static void main(String[] args) {
        String alunos[] = { "FELIPE", "LUCAS", "JULIA", "MARIA" };

        for(String aluno : alunos) {
            System.out.println(aluno);
        }
    }
}