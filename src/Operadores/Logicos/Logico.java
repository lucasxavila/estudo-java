package Operadores.Logicos;

// Permitem criar expressões lógicas maiores, a partir da junção de duas ou mais expressões

public class Logico {
    public static void main(String[] args) {
        boolean condicao1 = true;
        boolean condicao2 = false;

        // Operador lógico '&&' ou 'E'
        // Significa: "Se condicao1 e condicao2 forem verdadeiras, executar código"

        if (condicao1 && condicao2)
            System.out.println("Os dois valores precisam ser verdadeiros");

        if (condicao1 || condicao2)
            System.out.println("Um dos valores precisa ser verdadeiro");

        if (1 == 1 && 2 < 3)
            System.out.println("Verdadeiro");

        if (1 == 1 && 2 > 3)
            System.out.println("Falso");

        if ((1 == 1 && 2 > 3) || 4 < 5)
            System.out.println("Verdadeiro");

        if ((1 == 1 && 2 > 3) && 4 < 5)
            System.out.println("Falso");
    }
}

/*
    Obs:
    Existem também os operadores bitwise: '&' e '|'.
    As diferenças para os operadores lógicos: '&&' e '||':
    ## Foco
    - Lógicos: Avaliar condições (true ou false)
    - Bitwise: Manipular os bits (0 e 1) de nº inteiros
    ## Curto-circuito
    - Lógicos: Sim, para a execução assim que o resultado é garantido
    - Bitwise: Não, sempre avalia ambos os lados da expressão
*/
