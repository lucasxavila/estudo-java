package POO.Enum;

public enum EstadoBrasileiro {
    PIAUI ("Piauí", "PI"),
    MARANHAO ("Maranhão", "MA"),
    SAO_PAULO ("São Paulo", "SP"),
    RIO_DE_JANEIRO ("Rio de Janeiro", "RJ"),
    CEARA ("Ceará", "CE")
    ;

    private String nome;
    private String singla;

    private EstadoBrasileiro (String nome, String sigla) {
        this.nome = nome;
        this.singla = sigla;
    }

    public String getNome() {
        return nome;
    }

    public String getSingla() {
        return singla;
    }
}
