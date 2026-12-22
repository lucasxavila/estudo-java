package POO.Construtor;

/*
    # Existem 3 pessoas no sistema sem nenhuma característica

    public class ConstrutorPessoa {
        public static void main(String[] args) {
            Pessoa carlos = new Pessoa();
            Pessoa lucas = new Pessoa();
            Pessoa diego = new Pessoa();
        }
    }
*/

public class ConstrutorPessoa {
    public static void main(String[] args) {
        Pessoa carlos = new Pessoa("Carlos Henrique");
        Pessoa lucas = new Pessoa("Lucas Silva");
        Pessoa diego = new Pessoa("Diego Felipe");
    }
}
