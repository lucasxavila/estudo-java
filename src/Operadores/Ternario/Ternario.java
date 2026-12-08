package Operadores.Ternario;

// É um 'if/else', porém representado pelos símbolos "?" e ":"
// Fórmula:
// <Expressão Condicional> ? <Caso condição seja true> : <Caso condição seja false>

public class Ternario {
    public static void main(String[] args) {
        String nome = "Lucas";
        int idade = 24;
        final int MAIOR_IDADE = 18; // Obs: Duas variáveis com nomeações diferentes
        boolean maiorIdade = idade >= MAIOR_IDADE;

        String mensagem = nome + (maiorIdade ? " é maior de idade" : " é menor de  idade");
        System.out.println(mensagem);

        // Representa a mesma coisa que:
        if (idade >= MAIOR_IDADE)
            System.out.println(nome + " é maior de idade");
        else
            System.out.println(nome + " é menor de idade");
    }
}
