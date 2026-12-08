package Sintaxe.PalavrasReservadas;

// As palavras reservadas são as de laranja, por exemplo: try, catch, throw, etc

public class TratamentoDeExcecoes {
    // 'throws' avisa que o método pode lançar uma exceção verificada
    static void validarIdade(int idade) throws IllegalArgumentException {
        if (idade < 18) {
            throw new IllegalArgumentException("Idade mínima é 18 anos."); // 'throw' lança o erro
        }
        System.out.println("Acesso liberado!");
    }

    public static void main(String[] args) {
        try {
            validarIdade(15);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        } finally {
            System.out.println("Bloco finally sempre executa, com ou sem erro.");
        }
    }
}
