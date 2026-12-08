package Operadores.Aritmeticos;

public class Concatenacao {
    public static void main(String[] args) {
        String nomeCompleto = "LINGUAGEM" + "JAVA";
        String concatenacao = "?";

        concatenacao = 1+1+1+"1"; // 31
        concatenacao = 1+"1"+1+1; // 1111, obs: se concatenar um, os demais também serão
        concatenacao = 1+"1"+1+"1"; // 1111
        concatenacao = "1"+1+1+1; // 1111
        concatenacao = "1"+(1+1+1); // 13
    }
}
