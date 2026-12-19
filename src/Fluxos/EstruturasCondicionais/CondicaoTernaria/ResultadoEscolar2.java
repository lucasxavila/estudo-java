package Fluxos.EstruturasCondicionais.CondicaoTernaria;

// mesmo estudado em: src\Operadores\Ternario\Ternario.java

// Cenário 2 - Encadeada
public class ResultadoEscolar2 {
    public static void main(String[] args) {
        int nota = 7;
        String resultado = nota >=7 ? "Aprovado" : nota >= 5 && nota < 7 ? "Recuperação" : "Reprovado";
        System.out.println(resultado);
    }
}
