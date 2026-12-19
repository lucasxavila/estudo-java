package Fluxos.EstruturasExcepcionais;

// try-catch: Tenta rodar e captura o erro se falhar.
// finally: Executa sempre no final, dando erro ou não.
// throw: Lança um erro manualmente.

// Estrutura: try { bloco de risco } catch(tipo e variável do erro) { tratamento } finally { execução garantida }

public class ExemploExcecao {
    public static void main(String[] args) {
        try {
            Number valor = Double.valueOf("a1.75");
            System.out.println(valor);
        } catch(NumberFormatException ex) {
            System.out.println("Número inválido");
        }
    }
}
