package POO.Construtor;

import java.util.Date;

public class Pessoa {
    String nome;
    Date dataNascimento;
    String endereco;
    Long telefone;

    // se o nome do parâmetro for igual, use a palavra reservada this
    // this.nome = nome
    Pessoa (String novoNome) {
        nome = novoNome;
    }
}

/*
    # Ex. com sombreamento de variáveis (this.nome do atributo = parâmetro):
    Pessoa (String nome) {
        this.nome = nome;
    }
*/

