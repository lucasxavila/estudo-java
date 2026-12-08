package Sintaxe.PalavrasReservadas;

// As palavras reservadas são as de laranja, por exemplo: var, record e yield

public class PalavrasContextuais {
    // 'record' cria uma classe imutável de dados em uma linha
    record Produto(String nome, double preco) {}

    public static void main(String[] args) {
        var produto = new Produto("Teclado Mecânico", 250.0); // 'var' infere o tipo automaticamente
        var dia = "SEGUNDA";

        // 'yield' retorna um valor dentro de um bloco em Switch Expressions
        var mensagem = switch (dia) {
            case "SEGUNDA", "TERCA" -> {
                System.out.println("Calculando expediente...");
                yield "Dia útil";
            }
            default -> "Outro dia";
        };

        System.out.println(produto.nome() + " - " + mensagem);
    }
}
