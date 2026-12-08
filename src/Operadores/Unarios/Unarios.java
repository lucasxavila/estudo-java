package Operadores.Unarios;

public class Unarios {
    public static void main(String[] args) {
        int numero = +5; // ou somente 5

        // Imprimindo o número negativo
        System.out.println(-numero);

        // Incrementando número em mais 1 número, imprime 6
        numero++;
        System.out.println(numero);

        // Incrementando número em mais 1 número, imprime 7
        System.out.println(numero++); // vai continuar sendo 6

        System.out.println(numero); // agora sim, número virou 7

        // Para ser somar 1 direto, sem precisar fazer os 2 System.out.println
        System.out.println(++numero); // ordem de precedência

        boolean verdadeiro = true;
        System.out.println("Inverteu " + !verdadeiro);
    }
}
