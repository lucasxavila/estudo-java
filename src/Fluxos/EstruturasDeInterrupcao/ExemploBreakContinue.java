package Fluxos.EstruturasDeInterrupcao;

// break: Interrompe e sai do loop ou switch na hora

// continue: Pula a repetição atual e vai para a próxima

public class ExemploBreakContinue {
    public static void main(String[] args) {
        // Exemplo de uso do break para interromper no 3
        for(int numero = 1; numero <= 5; numero++) {
            if(numero == 3)
                break;
            System.out.println(numero);
        }

        System.out.println("---------------");

        // Exemplo de uso do continue para pular o 3
        for(int numero = 1; numero <= 5; numero++) {
            if(numero == 3)
                continue;
            System.out.println(numero);
        }
    }
}
