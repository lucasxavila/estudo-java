package Sintaxe.PalavrasReservadas;

// As palavras reservadas são as de laranja, por exemplo: public, private e protected

public class ModificadoresDeAcesso {
    public String visivelEmTodoProjeto = "Público";
    protected String visivelNoPacoteEHeranca = "Protegido";
    private String visivelApenasNestaClasse = "Privado";

    public String getSegredo() {
        return visivelApenasNestaClasse;
    }

    public static void main(String[] args) {
        ModificadoresDeAcesso exemplo = new ModificadoresDeAcesso();
        System.out.println(exemplo.visivelEmTodoProjeto);
        System.out.println(exemplo.visivelNoPacoteEHeranca);
        System.out.println(exemplo.getSegredo());
    }
}
