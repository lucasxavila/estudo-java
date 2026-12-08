package Sintaxe.PalavrasReservadas;

// As palavras reservadas são as de laranja, por exemplo: interface, enum, implements, etc

enum Status { ATIVO, INATIVO }

interface Autenticavel {
    boolean autenticar();
}

class Usuario {
    protected String nome;
    public Usuario(String nome) {
        this.nome = nome; // 'this' referencia o atributo da própria classe
    }
}

public class OrientacaoAObjetos extends Usuario implements Autenticavel {
    public OrientacaoAObjetos(String nome) {
        super(nome); // 'super' chama o construtor da classe mãe (Usuario)
    }

    @Override
    public boolean autenticar() {
        return true;
    }

    public static void main(String[] args) {
        OrientacaoAObjetos user = new OrientacaoAObjetos("Lucas"); // 'new' instancia o objeto
        Status status = Status.ATIVO;
        if (user instanceof Usuario) { // Verifica o tipo do objeto em execução
            System.out.println(user.nome + " | Status: " + status + " | Logado: " + user.autenticar());
        }
    }
}

